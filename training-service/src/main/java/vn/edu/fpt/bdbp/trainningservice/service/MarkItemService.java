package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.entity.MarkItem;
import java.util.List;

public interface MarkItemService {
    MarkItem create(MarkItem markItem);
    List<MarkItem> createBulk(List<MarkItem> markItems);
    List<MarkItem> getAll();
    MarkItem getById(Integer id);
    MarkItem update(Integer id, MarkItem markItem);
    void delete(Integer id);
    List<MarkItem> getByGradeReport(Integer gradeReportId);
}