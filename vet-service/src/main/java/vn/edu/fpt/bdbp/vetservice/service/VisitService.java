package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.vetservice.dto.VisitResponse;
import vn.edu.fpt.bdbp.vetservice.entity.Visit;
import vn.edu.fpt.bdbp.vetservice.repository.VisitRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VisitService {

    private final VisitRepository repository;

    public List<VisitResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public VisitResponse getById(Integer id) {
        Visit visit = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visit not found"));
        return toResponse(visit);
    }

    public VisitResponse create(Visit visit) {
        return toResponse(repository.save(visit));
    }

    public VisitResponse update(Integer id, Visit updated) {
        Visit visit = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visit not found"));

        visit.setVisitDate(updated.getVisitDate());
        visit.setVeterinarian(updated.getVeterinarian());
        visit.setDiseaseName(updated.getDiseaseName());
        visit.setSymptoms(updated.getSymptoms());
        visit.setNote(updated.getNote());

        return toResponse(repository.save(visit));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Visit not found");
        }
        repository.deleteById(id);
    }

    private VisitResponse toResponse(Visit visit) {
        return VisitResponse.builder()
                .id(visit.getId())
                .medicalRecordId(
                        visit.getMedicalRecord() != null
                                ? visit.getMedicalRecord().getId()
                                : null
                )
                .visitDate(visit.getVisitDate())
                .veterinarianName(visit.getVeterinarian())
                .diseaseName(visit.getDiseaseName())
                .symptoms(visit.getSymptoms())
                .note(visit.getNote())
                .createdAt(visit.getCreatedAt())
                .build();
    }
}