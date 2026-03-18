package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.dto.SemesterSubjectBatchRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.SemesterSubject;

public interface SemesterSubjectService {
    SemesterSubject create(Long semesterId, Long subjectId, Long majorId);
    void addBatch(SemesterSubjectBatchRequest request);
}
