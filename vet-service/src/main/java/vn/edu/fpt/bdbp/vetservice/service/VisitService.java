package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;
import vn.edu.fpt.bdbp.vetservice.entity.PrescriptionRecord;
import vn.edu.fpt.bdbp.vetservice.entity.Visit;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository; // Import thêm repo thuốc
import vn.edu.fpt.bdbp.vetservice.repository.MedicalRecordRepository;
import vn.edu.fpt.bdbp.vetservice.repository.VisitRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VisitService {

    private final VisitRepository repository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final DrugRepository drugRepository; // Bổ sung kho thuốc để trừ số lượng

    public List<Visit> getAll() {
        // Trả trực tiếp list Entity từ database
        return repository.findAll();
    }

    public Visit getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visit not found"));
    }

    /**
     * HÀM CREATE ĐÃ ĐƯỢC NÂNG CẤP: Lưu lượt khám + Xử lý đơn thuốc + Trừ kho an toàn
     */
    @Transactional
    public Visit create(Visit visit) {
        // 1. Kiểm tra xem visit gửi lên có chứa thông tin ID hồ sơ không
        if (visit.getMedicalRecord() == null || visit.getMedicalRecord().getId() == null) {
            throw new RuntimeException("Lỗi: Không tìm thấy ID hồ sơ bệnh án gắn kèm!");
        }
        if (visit.getVisitDate() == null) {
            visit.setVisitDate(java.time.LocalDate.now());
        }

        // 2. Đi tìm ông "Cha" (MedicalRecord) thực sự trong DB
        Integer recordId = visit.getMedicalRecord().getId();
        MedicalRecord record = medicalRecordRepository.findById(recordId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hồ sơ với ID: " + recordId));

        // 3. Thiết lập mối quan hệ chính xác
        visit.setMedicalRecord(record);

        if (visit.getPrescriptions() != null && !visit.getPrescriptions().isEmpty()) {

            // TẠO DANH SÁCH MỚI CHỈ CHỨA CÁC ĐƠN THUỐC HỢP LỆ (Lọc bỏ các dòng trống)
            List<PrescriptionRecord> validPrescriptions = new ArrayList<>();

            for (PrescriptionRecord prescription : visit.getPrescriptions()) {

                String drugCode = prescription.getDrugCode();
                Integer quantity = prescription.getQuantity();

                if (drugCode == null || drugCode.isEmpty() || quantity == null || quantity <= 0) {
                    continue; // Bỏ qua nhưng KHÔNG add vào validPrescriptions
                }

                // Lấy thông tin thuốc từ kho
                Drug drug = drugRepository.findByCode(drugCode)
                        .orElseThrow(() -> new RuntimeException("Không tìm thấy thuốc có mã: " + drugCode));

                // KIỂM TRA TỒN KHO - Nếu thiếu thì báo lỗi ngay để Rollback
                if (drug.getQuantity() < quantity) {
                    throw new RuntimeException("Thuốc [" + drug.getName() + "] không đủ số lượng! " +
                            "Kho còn: " + drug.getQuantity() + ", Yêu cầu: " + quantity);
                }

                // Trừ số lượng tồn kho
                drug.setQuantity(drug.getQuantity() - quantity);

                // Quan trọng: Gắn ngược lại Lượt khám (Visit) cho Đơn thuốc (Prescription)
                prescription.setVisit(visit);

                // QUAN TRỌNG: Gắn object Drug vào để Hibernate biết khóa ngoại drug_code là gì
                prescription.setDrug(drug);

                // Đưa vào danh sách hợp lệ
                validPrescriptions.add(prescription);
            }

            // Ghi đè lại bằng danh sách đã lọc sạch sẽ
            visit.setPrescriptions(validPrescriptions);
        }

        // 4. Lưu visit (Lúc này nhờ CascadeType.ALL, danh sách thuốc cũng tự động lưu)
        Visit savedVisit = repository.save(visit);

        // 5. Cập nhật thông tin sang MedicalRecord
        record.setLastVisitDate(savedVisit.getVisitDate());

        // Cập nhật trạng thái chó (Nếu bạn đang quản lý trạng thái)
        if (record.getCurrentHealthStatus() == null || record.getCurrentHealthStatus().equals("KHỎE_MẠNH")) {
            record.setCurrentHealthStatus("ĐANG_ĐIỀU_TRỊ");
        }

        medicalRecordRepository.save(record);

        return savedVisit;
    }

    @Transactional
    public Visit update(Integer id, Visit updated) {
        Visit visit = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visit not found"));

        visit.setVisitDate(updated.getVisitDate());
        visit.setVeterinarian(updated.getVeterinarian());
        visit.setDiseaseName(updated.getDiseaseName());
        visit.setSymptoms(updated.getSymptoms());
        visit.setNote(updated.getNote());

        Visit saved = repository.save(visit);

        // Cập nhật lại ngày khám ở bảng mẹ nếu cần
        if (saved.getMedicalRecord() != null) {
            MedicalRecord record = saved.getMedicalRecord();
            record.setLastVisitDate(saved.getVisitDate());
            medicalRecordRepository.save(record);
        }

        return saved;
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}