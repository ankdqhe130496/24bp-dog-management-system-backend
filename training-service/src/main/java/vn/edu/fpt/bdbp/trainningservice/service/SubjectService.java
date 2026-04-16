package vn.edu.fpt.bdbp.trainningservice.service;
import org.springframework.data.domain.Page;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;

import java.util.List;

public interface  SubjectService {
    Subject create(SubjectRequest request);
    Subject update(Long id, SubjectRequest request);
    void delete(Long id);
    List<Subject> getAll();
    Page<Subject> getAll(String search, int page, int size);
    Subject findById(Long id);
}
