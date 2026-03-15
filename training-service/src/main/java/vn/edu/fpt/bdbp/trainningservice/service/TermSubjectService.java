package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.dto.TermSubjectDTO;
import vn.edu.fpt.bdbp.trainningservice.entity.TermSubject;

import java.util.List;

public interface TermSubjectService {
    List<TermSubject> getAll(String keyword, Integer termCode);
    TermSubject create(TermSubject termSubject);
    TermSubject update(Integer id, TermSubject termSubject);
    TermSubject getById(Integer id);
    void delete(Integer id);
}
