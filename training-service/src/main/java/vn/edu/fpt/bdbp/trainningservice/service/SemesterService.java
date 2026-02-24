package vn.edu.fpt.bdbp.trainningservice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import java.util.List;

public interface SemesterService {
    Semester create(Semester semester);
    List<Semester> getAll();
    Page<Semester> search(String keyword, Pageable pageable);
    Semester getById(Integer id);
    Semester update(Integer id, Semester semester);
    void delete(Integer id);
}
