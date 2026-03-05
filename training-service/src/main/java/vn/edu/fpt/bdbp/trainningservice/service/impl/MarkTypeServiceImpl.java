package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.entity.MarkType;
import vn.edu.fpt.bdbp.trainningservice.repository.MarkTypeRepository;
import vn.edu.fpt.bdbp.trainningservice.service.MarkTypeService;
import java.util.List;

@Service
@RequiredArgsConstructor

public class MarkTypeServiceImpl implements MarkTypeService {
    private final MarkTypeRepository repository;

    @Override
    public MarkType create(MarkType markType) {
        return repository.save(markType);
    }

    @Override
    public List<MarkType> getAll() {
        return repository.findAll();
    }

    @Override
    public Page<MarkType> search(String keyword, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return repository.findAll(pageable);
        }
        return repository.findByNameContainingIgnoreCase(keyword, pageable);
    }

    @Override
    public MarkType update(Integer id, MarkType markType) {
        MarkType existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("MarkType not found with ID: " + id));

        existing.setName(markType.getName());
        existing.setDescription(markType.getDescription());

        return repository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
