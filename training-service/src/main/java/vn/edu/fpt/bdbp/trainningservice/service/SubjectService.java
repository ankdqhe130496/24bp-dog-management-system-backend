package vn.edu.fpt.bdbp.trainningservice.service;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;

import java.util.List;

public interface  SubjectService {
    Subject create(SubjectRequest request);
    Subject update(Long id, SubjectRequest request);
    void delete(Long id);
    List<Subject> getAll();
    Subject findById(Long id);

}
