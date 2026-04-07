package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.dto.VisitRequest;
import vn.edu.fpt.bdbp.vetservice.entity.*;
import vn.edu.fpt.bdbp.vetservice.repository.DiseaseDictionaryRepository;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;
import vn.edu.fpt.bdbp.vetservice.repository.MedicalRecordRepository;
import vn.edu.fpt.bdbp.vetservice.repository.VisitRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VisitService {

    private final VisitRepository repository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final DrugRepository drugRepository;
    private final DiseaseDictionaryRepository diseaseDictionaryRepository;

    // --- TIÊM APPOINTMENT SERVICE VÀO ĐÂY ---
    private final AppointmentService appointmentService;

    /**
     * Trả về trực tiếp danh sách Entity Visit
     */
    public List<Visit> getAll() {
        return repository.findAll();
    }

    /**
     * Trả về trực tiếp Entity Visit theo ID
     */
    public Visit getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lượt khám với ID: " + id));
    }

    /**
     * HÀM CREATE: Lưu lượt khám + Xử lý đơn thuốc chi tiết + Trừ kho + Cập nhật bệnh án
     */
    @Transactional
    public Visit create(VisitRequest request) {
        Visit visit = new Visit();

        // 1. Kiểm tra & Gắn Hồ sơ bệnh án
        if (request.getMedicalRecord() == null || request.getMedicalRecord().getId() == null) {
            throw new RuntimeException("Lỗi: Lượt khám phải gắn liền với một mã hồ sơ bệnh án!");
        }
        MedicalRecord record = medicalRecordRepository.findById(request.getMedicalRecord().getId())
                .orElseThrow(() -> new RuntimeException("Hồ sơ bệnh án không tồn tại!"));
        visit.setMedicalRecord(record);

        // 2. Thiết lập thông tin cơ bản
        visit.setVisitDate(request.getVisitDate() != null ? request.getVisitDate() : LocalDate.now());
        visit.setVeterinarian(request.getVeterinarian());
        visit.setDiseaseName(request.getDiseaseName());
        visit.setSymptoms(request.getSymptoms());
        visit.setNote(request.getNote());
        visit.setSurgicalProcedure(request.getSurgicalProcedure());
        visit.setNextDueDate(request.getNextDueDate());

        // 3. Xử lý Bệnh lý (ĐÂY LÀ CHỖ FIX LỖI DANH MỤC "Chưa phân loại")
        if (request.getDiseaseDictionaryId() != null) {
            DiseaseDictionary dd = diseaseDictionaryRepository.findById(request.getDiseaseDictionaryId())
                    .orElse(null);
            visit.setDiseaseDictionary(dd);
        }

        // 4. Xử lý Đơn thuốc & TRỪ KHO (Giữ nguyên logic xịn của Nam)
        if (request.getPrescriptions() != null && !request.getPrescriptions().isEmpty()) {
            List<PrescriptionRecord> validPrescriptions = new ArrayList<>();

            for (VisitRequest.PrescriptionRequest pReq : request.getPrescriptions()) {
                if (pReq.getDrugCode() == null || pReq.getQuantity() == null || pReq.getQuantity() <= 0) continue;

                // Tìm thuốc trong kho (Dùng hàm findByCode như code cũ của Nam)
                Drug drug = drugRepository.findByCode(pReq.getDrugCode())
                        .orElseThrow(() -> new RuntimeException("Thuốc [" + pReq.getDrugCode() + "] không tồn tại trong kho!"));

                // Kiểm tra và trừ tồn kho
                if (drug.getQuantity() < pReq.getQuantity()) {
                    throw new RuntimeException("Thuốc [" + drug.getName() + "] không đủ! Kho: " + drug.getQuantity());
                }
                drug.setQuantity(drug.getQuantity() - pReq.getQuantity());
                drugRepository.save(drug); // Lưu lại số lượng tồn kho mới

                // Đổ dữ liệu từ DTO sang Entity
                PrescriptionRecord p = new PrescriptionRecord();
                p.setDrug(drug);
                p.setQuantity(pReq.getQuantity());
                p.setDosage(pReq.getDosage());
                p.setUsageRoute(pReq.getUsageRoute());
                p.setFrequency(pReq.getFrequency());
                p.setVisit(visit); // Cực kỳ quan trọng để không bị lỗi null visit_id

                validPrescriptions.add(p);
            }
            visit.setPrescriptions(validPrescriptions);
        }

        // 5. Lưu Visit & Cập nhật MedicalRecord
        Visit savedVisit = repository.save(visit);

        record.setLastVisitDate(savedVisit.getVisitDate());

        // Cập nhật trạng thái chó
        if ("KHỎE_MẠNH".equals(record.getCurrentHealthStatus())) {
            record.setCurrentHealthStatus("ĐANG_ĐIỀU_TRỊ");
        }
        medicalRecordRepository.save(record);

        // --- GỌI APPOINTMENT SERVICE ĐỂ TẠO LỊCH TỰ ĐỘNG ---
        if (savedVisit.getNextDueDate() != null) {
            appointmentService.createAutoAppointment(
                    record,
                    savedVisit.getNextDueDate(),
                    "Tái khám: " + savedVisit.getDiseaseName(),
                    savedVisit.getVeterinarian()
            );
        }

        return savedVisit;
    }

    /**
     * HÀM UPDATE: Cập nhật thông tin khám và thủ thuật ngoại khoa
     */
    @Transactional
    public Visit update(Integer id, VisitRequest request) {
        // 1. Lấy dữ liệu cũ từ DB
        Visit visit = getById(id);

        // 2. Cập nhật các trường String/LocalDate đơn giản
        visit.setVisitDate(request.getVisitDate());
        visit.setVeterinarian(request.getVeterinarian());
        visit.setDiseaseName(request.getDiseaseName());
        visit.setSymptoms(request.getSymptoms());
        visit.setNote(request.getNote());
        visit.setSurgicalProcedure(request.getSurgicalProcedure());
        visit.setNextDueDate(request.getNextDueDate()); // ĐÃ THÊM DÒNG NÀY VÀO ĐÂY

        // 3. Xử lý Bệnh lý (Tự động nhảy Category dựa trên ID)
        if (request.getDiseaseDictionaryId() != null) {
            // Tìm bệnh trong từ điển theo ID gửi từ FE
            DiseaseDictionary dd = diseaseDictionaryRepository.findById(request.getDiseaseDictionaryId())
                    .orElseThrow(() -> new RuntimeException("Bệnh lý không tồn tại"));
            visit.setDiseaseDictionary(dd);
        }

        // 4. XỬ LÝ ĐƠN THUỐC (Fix lỗi drug_code cannot be null)
        // 4. CẬP NHẬT ĐƠN THUỐC
        visit.getPrescriptions().clear(); // Xóa sạch list cũ

        if (request.getPrescriptions() != null) {
            for (VisitRequest.PrescriptionRequest pReq : request.getPrescriptions()) {
                PrescriptionRecord p = new PrescriptionRecord();

                // --- FIX LỖI DRUG_CODE ---
                // Phải tìm Object Drug từ database lên rồi gán vào
                Drug drug = drugRepository.findByCode(pReq.getDrugCode()) // Hoặc findByCode tùy vào hàm trong DrugRepository của Nam
                        .orElseThrow(() -> new RuntimeException("Không tìm thấy thuốc: " + pReq.getDrugCode()));

                p.setDrug(drug); // Lệnh này mới là lệnh báo cho Hibernate chèn drug_code vào DB!
                // -------------------------

                p.setQuantity(pReq.getQuantity());
                p.setDosage(pReq.getDosage());
                p.setUsageRoute(pReq.getUsageRoute());
                p.setFrequency(pReq.getFrequency());

                p.setVisit(visit); // Gán quan hệ để có visit_id
                visit.getPrescriptions().add(p);
            }
        }

        // 5. Lưu lại (Hibernate sẽ tự DELETE thuốc cũ và INSERT thuốc mới)
        Visit savedVisit = repository.save(visit);

        // --- GỌI APPOINTMENT SERVICE ĐỂ TẠO LỊCH TỰ ĐỘNG KHI UPDATE (NẾU CÓ) ---
        if (savedVisit.getNextDueDate() != null) {
            appointmentService.createAutoAppointment(
                    savedVisit.getMedicalRecord(),
                    savedVisit.getNextDueDate(),
                    "Tái khám: " + savedVisit.getDiseaseName(),
                    savedVisit.getVeterinarian()
            );
        }

        return savedVisit;
    }

    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) throw new RuntimeException("Không tìm thấy lượt khám để xóa!");
        repository.deleteById(id);
    }
}