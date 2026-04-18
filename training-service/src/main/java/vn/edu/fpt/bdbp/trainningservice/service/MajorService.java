package vn.edu.fpt.bdbp.trainningservice.service;

import org.springframework.data.domain.Page;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;

import java.util.List;

public interface MajorService {
    Major create(String name);

    List<Major> getAll();
    Page<Major> getAll(String search, int page, int size);
    Major update(Long id, String name);
}
