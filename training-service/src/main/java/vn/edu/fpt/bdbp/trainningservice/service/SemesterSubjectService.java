package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.dto.SemesterSubjectBatchRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import vn.edu.fpt.bdbp.trainningservice.entity.SemesterSubject;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;

import java.util.List;

public interface SemesterSubjectService {
    SemesterSubject create(Long semesterId, Long subjectId, Long majorId);

    List<Major> getMajorsBySemesterId(Long semesterId);

    void addMajorsToSemester(Long semesterId, List<Long> majorIds);

    void addSubjectsToMajor(Long semesterId, Long majorId, List<Long> subjectIds);

    List<Subject> getSubjectsByMajor(Long semesterId, Long majorId);
    List<Subject> getSubjectsBySemesterId(Long semesterId);
    void addCommonSubjectsToSemester(Long semesterId, List<Long> subjectIds);
    List<Subject> getSubjectsIncludingCommon(Long semesterId, Long majorId);

}
