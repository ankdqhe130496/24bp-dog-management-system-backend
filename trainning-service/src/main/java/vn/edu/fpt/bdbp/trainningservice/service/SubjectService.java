package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.dto.SubjectDTO;

import java.util.List;

public interface SubjectService {
    List<SubjectDTO> getAllSubjects();
    SubjectDTO createSubject(SubjectDTO subjectDTO);
    SubjectDTO updateSubject(Integer id, SubjectDTO subjectDTO);
    void deleteSubject(Integer id);
}
