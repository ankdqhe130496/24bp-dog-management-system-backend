package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.dto.VisitResponse;
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;
import vn.edu.fpt.bdbp.vetservice.entity.Visit;
import vn.edu.fpt.bdbp.vetservice.repository.MedicalRecordRepository;
import vn.edu.fpt.bdbp.vetservice.repository.VisitRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VisitService {

    private final VisitRepository repository;
    private final MedicalRecordRepository medicalRecordRepository;

    public List<Visit> getAll() {
        // Trả trực tiếp list Entity từ database
        return repository.findAll();
    }

    public Visit getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visit not found"));
    }

    @Transactional
    public Visit create(Visit visit) {
        // 1. Kiểm tra xem visit gửi lên có chứa thông tin ID hồ sơ không
        // Lưu ý: Nếu React gửi trường medicalRecordId, bạn cần lấy nó ra
        if (visit.getMedicalRecord() == null || visit.getMedicalRecord().getId() == null) {
            throw new RuntimeException("Lỗi: Không tìm thấy ID hồ sơ bệnh án gắn kèm!");
        }

        // 2. Đi tìm ông "Cha" (MedicalRecord) thực sự trong DB
        Integer recordId = visit.getMedicalRecord().getId();
        MedicalRecord record = medicalRecordRepository.findById(recordId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hồ sơ với ID: " + recordId));

        // 3. Thiết lập mối quan hệ chính xác
        visit.setMedicalRecord(record);

        // 4. Lưu visit (Lúc này mới có khóa ngoại chuẩn)
        Visit savedVisit = repository.save(visit);

        // 5. Cập nhật thông tin sang MedicalRecord
        record.setLastVisitDate(savedVisit.getVisitDate());
        // Nếu bạn muốn cập nhật trạng thái chó ở đây luôn:
        // record.setCurrentHealthStatus("ĐANG_ĐIỀU_TRỊ");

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