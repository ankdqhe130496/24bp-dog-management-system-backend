package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.entity.Mark;
import java.util.List;

public interface MarkService {
    Mark create(Mark mark);
    List<Mark> getAll();
    Mark getById(Integer id);
    Mark update(Integer id, Mark mark);
    void delete(Integer id);
}