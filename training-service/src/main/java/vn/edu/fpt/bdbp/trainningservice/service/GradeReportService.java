package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.entity.GradeReport;
import java.util.List;

public interface GradeReportService {
    GradeReport create(GradeReport gradeReport);
    List<GradeReport> getAll();
    GradeReport getById(Integer id);
    GradeReport update(Integer id, GradeReport gradeReport);
    void delete(Integer id);


    GradeReport calculateFinalScore(Integer gradeReportId);
}