package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SubjectService {
    Subject create(Subject subject);
    List<Subject> getAll();
    Subject getById(Integer id);
    Subject update(Integer id, Subject subject);
    void delete(Integer id);
    Page<Subject> search(String keyword, Pageable pageable);
}