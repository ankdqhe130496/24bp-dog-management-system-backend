package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import java.util.List;

public interface MajorService {
    Major create(Major major);
    List<Major> getAll(String keyword);
    Major getById(Integer id);
    Major update(Integer id, Major major);
    void delete(Integer id);
}