package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.entity.MarkItem;
import vn.edu.fpt.bdbp.trainningservice.repository.MarkItemRepository;
import vn.edu.fpt.bdbp.trainningservice.service.MarkItemService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MarkItemServiceImpl implements MarkItemService {

    private final MarkItemRepository repository;

    @Override
    public MarkItem create(MarkItem markItem) {
        return repository.save(markItem);
    }

    @Override
    public List<MarkItem> createBulk(List<MarkItem> markItems) {
        return repository.saveAll(markItems);
    }

    @Override
    public List<MarkItem> getAll() {
        return repository.findAll();
    }

    @Override
    public MarkItem getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy MarkItem với ID: " + id));
    }

    @Override
    public MarkItem update(Integer id, MarkItem markItem) {
        MarkItem existing = getById(id);
        existing.setMarkTypeId(markItem.getMarkTypeId());
        existing.setWeight(markItem.getWeight());
        existing.setGradeReportId(markItem.getGradeReportId());
        return repository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public List<MarkItem> getByGradeReport(Integer gradeReportId) {
        return repository.findByGradeReportId(gradeReportId);
    }
}