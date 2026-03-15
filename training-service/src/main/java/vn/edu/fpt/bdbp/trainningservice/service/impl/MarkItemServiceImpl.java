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
        markItem.setIsActive(true);
        return repository.save(markItem);
    }

    @Override
    public List<MarkItem> createBulk(List<MarkItem> markItems) {
        markItems.forEach(item -> item.setIsActive(true));
        return repository.saveAll(markItems);
    }

    @Override
    public List<MarkItem> getAll(String keyword, Integer gradeReportId) {
        if (gradeReportId != null) {
            return repository.findByGradeReportIdAndIsActiveTrue(gradeReportId);
        }

        if (keyword != null && !keyword.trim().isEmpty()) {
            try {
                Integer id = Integer.parseInt(keyword);
                return repository.findByGradeReportIdAndIsActiveTrue(id);
            } catch (NumberFormatException e) {
                return List.of();
            }
        }
        return repository.findAllByIsActiveTrue();
    }

    @Override
    public MarkItem getById(Integer id) {
        return repository.findById(id)
                .filter(MarkItem::getIsActive)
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
        MarkItem existing = getById(id);
        existing.setIsActive(false);
        repository.save(existing);
    }


}