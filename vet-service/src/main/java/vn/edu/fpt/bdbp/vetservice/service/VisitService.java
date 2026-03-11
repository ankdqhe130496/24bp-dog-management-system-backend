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
        // 1. Lưu visit
        Visit savedVisit = repository.save(visit);

        // 2. Cập nhật thông tin sang MedicalRecord (Hồ sơ mẹ)
        if (savedVisit.getMedicalRecord() != null) {
            MedicalRecord record = savedVisit.getMedicalRecord();
            record.setLastVisitDate(savedVisit.getVisitDate());
            // Bạn có thể cập nhật health status ở đây nếu muốn
            medicalRecordRepository.save(record);
        }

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
