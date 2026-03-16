package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterRepository;
import vn.edu.fpt.bdbp.trainningservice.service.SemesterService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SemesterServiceImpl implements SemesterService {
    private final SemesterRepository repository;

    @Override
    public Semester create(Semester semester) {
        if (semester.getIsActive() == null) {
            semester.setIsActive(true);
        }
        return repository.save(semester);
    }


    @Override
    public List<Semester> getAll(String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            try {
                return repository.findByTermCodeAndIsActiveTrue(Integer.parseInt(keyword));
            } catch (Exception e) {
                return List.of();
            }
        }
        return repository.findAllByIsActiveTrue();
    }


    @Override
    public Semester getById(Integer id) {
        return repository.findById(id)
                .filter(Semester::getIsActive)
                .orElseThrow(() -> new RuntimeException("Semester not found with ID: " + id));
    }

    @Override
    public Semester update(Integer id, Semester semester) {
        Semester existing = getById(id);
        existing.setTermCode(semester.getTermCode());
        existing.setStartDate(semester.getStartDate());
        existing.setEndDate(semester.getEndDate());
        if (semester.getIsActive() != null) {
            existing.setIsActive(semester.getIsActive());
        }
        return repository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        Semester existing = getById(id);
        existing.setIsActive(false);
        repository.save(existing);
    }
}
