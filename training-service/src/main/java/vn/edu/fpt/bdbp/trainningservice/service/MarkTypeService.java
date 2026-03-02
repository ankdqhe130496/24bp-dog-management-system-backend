package vn.edu.fpt.bdbp.trainningservice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.edu.fpt.bdbp.trainningservice.entity.MarkType;
import java.util.List;

public interface MarkTypeService {
    MarkType create(MarkType markType);
    List<MarkType> getAll();
    Page<MarkType> search(String keyword, Pageable pageable);
    MarkType update(Integer id, MarkType markType);
    void delete(Integer id);
}
