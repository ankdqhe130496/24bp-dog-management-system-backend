package vn.edu.fpt.bdbp.trainningservice.service;

import org.springframework.data.domain.Page;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Syllabus;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusComponent;

import java.util.List;

public interface SyllabusService {
    void createSyllabus(SyllabusRequest request, String username);
    List<Syllabus> getBySubject(Long subjectId);
    Syllabus getById(Long id);
    void updateSyllabus(Long id, SyllabusRequest syllabus, String username);
    void deleteSyllabus(Long id, String username);
    void activateSyllabus(Long id, String username);
    List<Syllabus> getBySubjectId(Long subjectId);
    List<SyllabusComponent> getBySyllabusId(Long syllabusId);
    List<Syllabus> getAll();
    Page<Syllabus> getAll(int page, int size);

}
