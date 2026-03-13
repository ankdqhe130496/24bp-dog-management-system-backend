package vn.edu.fpt.bdbp.trainningservice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import java.util.List;

public interface MajorService {
    Major create(Major major);
    List<Major> getAll();
    Major getById(Integer id);
    Major update(Integer id, Major major);
    void delete(Integer id);
    Page<Major> search(String keyword, Pageable pageable);
}