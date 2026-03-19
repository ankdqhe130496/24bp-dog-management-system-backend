package vn.edu.fpt.bdbp.trainningservice.service;

import org.springframework.data.domain.Page;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;

import java.util.List;

public interface  SubjectService {
    Subject create(String name, boolean isCommon);
    Subject update(Long id, String name, boolean isCommon);
    void delete(Long id);
    List<Subject> getAll();

}
