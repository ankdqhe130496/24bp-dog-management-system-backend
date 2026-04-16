package vn.edu.fpt.bdbp.trainningservice.service;

import org.springframework.data.domain.Page;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Syllabus;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusComponent;

import java.util.List;

public interface SyllabusService {
    Syllabus createSyllabus(SyllabusRequest request, String username);
    List<Syllabus> getBySubject(Long subjectId);
    Syllabus getById(Long id);
    void updateSyllabus(Long id, SyllabusRequest syllabus, String username);
    void deleteSyllabus(Long id);
    void activateSyllabus(Long id);
    List<Syllabus> getBySubjectId(Long subjectId);
    List<SyllabusComponent> getBySyllabusId(Long syllabusId);
    List<Syllabus> getAll();
    Page<Syllabus> getAll(String search, int page, int size);

}
