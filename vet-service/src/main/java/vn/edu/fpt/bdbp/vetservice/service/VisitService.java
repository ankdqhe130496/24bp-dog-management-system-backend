package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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
    public Visit create(Visit visit) {
        // 1. Kiểm tra Hồ sơ bệnh án (MedicalRecord)
        if (visit.getMedicalRecord() == null || visit.getMedicalRecord().getId() == null) {
            throw new RuntimeException("Lỗi: Lượt khám phải gắn liền với một mã hồ sơ bệnh án!");
        }

        MedicalRecord record = medicalRecordRepository.findById(visit.getMedicalRecord().getId())
                .orElseThrow(() -> new RuntimeException("Hồ sơ bệnh án không tồn tại!"));

        // 2. Thiết lập thông tin cơ bản
        visit.setMedicalRecord(record);
        if (visit.getVisitDate() == null) visit.setVisitDate(LocalDate.now());
        if (visit.getCreatedAt() == null) visit.setCreatedAt(LocalDateTime.now());

        // 3. Xử lý Đơn thuốc & Trừ kho (Bổ sung Liều lượng, Đường dùng, Tần suất)
        if (visit.getPrescriptions() != null && !visit.getPrescriptions().isEmpty()) {
            List<PrescriptionRecord> validPrescriptions = new ArrayList<>();

            for (PrescriptionRecord p : visit.getPrescriptions()) {
                if (p.getDrugCode() == null || p.getQuantity() == null || p.getQuantity() <= 0) continue;

                // Tìm thuốc trong kho
                Drug drug = drugRepository.findByCode(p.getDrugCode())
                        .orElseThrow(() -> new RuntimeException("Thuốc [" + p.getDrugCode() + "] không tồn tại trong kho!"));

                // Kiểm tra và trừ tồn kho
                if (drug.getQuantity() < p.getQuantity()) {
                    throw new RuntimeException("Thuốc [" + drug.getName() + "] không đủ! Kho: " + drug.getQuantity());
                }
                drug.setQuantity(drug.getQuantity() - p.getQuantity());
                drugRepository.save(drug);

                // Gắn quan hệ và giữ lại các trường y khoa mới
                p.setVisit(visit);
                p.setDrug(drug);
                // Các trường dosage, usageRoute, frequency sẽ được Hibernate tự map từ JSON gửi lên vào Entity

                validPrescriptions.add(p);
            }
            visit.setPrescriptions(validPrescriptions);
        }

        // 4. Liên kết với Từ điển bệnh lý (Nếu có ID bệnh gửi lên)
        if (visit.getDiseaseDictionary() != null && visit.getDiseaseDictionary().getId() != null) {
            DiseaseDictionary dd = diseaseDictionaryRepository.findById(visit.getDiseaseDictionary().getId())
                    .orElse(null);
            visit.setDiseaseDictionary(dd);
        }

        // 5. Lưu Visit & Cập nhật MedicalRecord
        Visit savedVisit = repository.save(visit);

        record.setLastVisitDate(savedVisit.getVisitDate());
        // Nếu chó đang "KHỎE_MẠNH" mà đi khám thì đổi sang "ĐANG_ĐIỀU_TRỊ"
        if ("KHỎE_MẠNH".equals(record.getCurrentHealthStatus())) {
            record.setCurrentHealthStatus("ĐANG_ĐIỀU_TRỊ");
        }
        medicalRecordRepository.save(record);

        return savedVisit;
    }

    /**
     * HÀM UPDATE: Cập nhật thông tin khám và thủ thuật ngoại khoa
     */
    @Transactional
    public Visit update(Integer id, Visit updated) {
        Visit visit = getById(id);

        // Cập nhật các trường thông tin khám
        visit.setVisitDate(updated.getVisitDate());
        visit.setVeterinarian(updated.getVeterinarian());
        visit.setDiseaseName(updated.getDiseaseName());
        visit.setSymptoms(updated.getSymptoms());
        visit.setNote(updated.getNote());

        // --- CẬP NHẬT TRƯỜNG Y KHOA MỚI ---
        visit.setSurgicalProcedure(updated.getSurgicalProcedure()); // Thủ thuật (khâu, nẹp...)

        if (updated.getDiseaseDictionary() != null) {
            visit.setDiseaseDictionary(updated.getDiseaseDictionary());
        }

        Visit saved = repository.save(visit);

        // Đồng bộ ngày khám cuối cùng sang MedicalRecord
        if (saved.getMedicalRecord() != null) {
            MedicalRecord record = saved.getMedicalRecord();
            record.setLastVisitDate(saved.getVisitDate());
            medicalRecordRepository.save(record);
        }

        return saved;
    }

    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) throw new RuntimeException("Không tìm thấy lượt khám để xóa!");
        repository.deleteById(id);
    }
}