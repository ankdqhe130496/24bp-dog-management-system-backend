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
        markType.setIsActive(true);
        return repository.save(markType);
    }

    @Override
    public List<MarkType> getAll(String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return repository.findByNameContainingAndIsActiveTrue(keyword);
        }
        return repository.findAllByIsActiveTrue();
    }

    @Override
    public MarkType getById(Integer id) {
        return repository.findById(id)
                .filter(MarkType::getIsActive)
                .orElseThrow(() -> new RuntimeException("MarkType not found or deleted"));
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
        MarkType markType = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("MarkType not found"));
        markType.setIsActive(false); // XÓA MỀM
        repository.save(markType);
    }
}
