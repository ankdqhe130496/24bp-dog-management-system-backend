package vn.edu.fpt.bdbp.trainningservice.service;

import org.springframework.data.domain.Page;
import vn.edu.fpt.bdbp.trainningservice.dto.SemesterRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;

import java.time.LocalDate;
import java.util.List;

/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
public interface SemesterService {
    Semester create(String name, LocalDate startDate, LocalDate endDate);
    Semester update(Long id, String name, LocalDate startDate, LocalDate endDate);
    void delete(Long id);
    List<Semester> getAll();
    Semester getById(Long id);
}