package vn.edu.fpt.bdbp.trainningservice.service;

import org.springframework.data.domain.Page;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.*;

import java.util.List;

public interface SemesterSubjectService {
    SemesterSubject create(Long semesterId, Long subjectId, Long majorId);

    List<Major> getMajorsBySemesterId(Long semesterId);

    void addMajorsToSemester(Long semesterId, List<Long> majorIds);

    void addSubjectsToMajor(Long semesterId, Long majorId, List<SubjectRequest> subjects);

    List<SemesterSubject> getSubjectsBySemesterId(Long semesterId);
    Page<SemesterSubject> getSubjectsBySemesterId(Long semesterId, int page, int size);

    List<SemesterSubject> getSubjectsIncludingCommon(Long semesterId, Long majorId);
    Page<SemesterSubject> getSubjectsIncludingCommon(Long semesterId, Long majorId, int page, int size);

    void assignSyllabus(Long semesterId, Long subjectId, Long syllabusId);

    List<SyllabusComponent> getSyllabusesBySemesterAndSubject(Long semesterId, Long subjectId);
}
