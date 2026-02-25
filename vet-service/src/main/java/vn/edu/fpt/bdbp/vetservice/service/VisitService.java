package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.vetservice.entity.Visit;
import vn.edu.fpt.bdbp.vetservice.repository.VisitRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VisitService {

    private final VisitRepository visitRepository;

    public List<Visit> getAll() {
        return visitRepository.findAll();
    }

    public Visit getById(Integer id) {
        return visitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visit not found"));
    }

    public List<Visit> getByMedicalRecordId(Integer medicalRecordId) {
        return visitRepository.findByMedicalRecordId(medicalRecordId);
    }

    public Visit create(Visit visit) {
        return visitRepository.save(visit);
    }

    public Visit update(Integer id, Visit visit) {
        Visit existing = getById(id);

        existing.setVisitDate(visit.getVisitDate());
        existing.setVeterinarian(visit.getVeterinarian());
        existing.setDiseaseName(visit.getDiseaseName());
        existing.setSymptoms(visit.getSymptoms());
        existing.setNote(visit.getNote());

        return visitRepository.save(existing);
    }

    public void delete(Integer id) {
        visitRepository.deleteById(id);
    }
}