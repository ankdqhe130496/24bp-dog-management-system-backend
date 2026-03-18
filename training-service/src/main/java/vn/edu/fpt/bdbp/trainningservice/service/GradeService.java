package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.entity.Grade;
/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
public interface GradeService {
    Grade createGrade(String dogCode, Long semesterId);

    void addScore(Long gradeId, Long subjectId, Long componentId, Double value);

    Double calculateAverage(Long gradeId, Long subjectId);
}
