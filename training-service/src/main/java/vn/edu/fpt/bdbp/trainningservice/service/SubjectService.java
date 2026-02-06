package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import java.util.List;

public interface SubjectService {
    Subject create(Subject subject);
    List<Subject> getAll();
    Subject getById(Integer id);
    Subject update(Integer id, Subject subject);
    void delete(Integer id);
}