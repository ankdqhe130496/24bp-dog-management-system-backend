package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.entity.Mark;
import vn.edu.fpt.bdbp.trainningservice.repository.MarkRepository;
import vn.edu.fpt.bdbp.trainningservice.service.MarkService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MarkServiceImpl implements MarkService {

    private final MarkRepository repository;

    @Override
    public Mark create(Mark mark) {
        mark.setIsActive(true);
        return repository.save(mark);
    }

    @Override
    public List<Mark> getAll(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return repository.findAllByIsActiveTrue();
        }

        try {
            Integer scoreItemId = Integer.parseInt(keyword);
            return repository.findByScoreItemIdAndIsActiveTrue(scoreItemId);
        } catch (NumberFormatException e) {
            return repository.findByNoteContainingAndIsActiveTrue(keyword);
        }
    }

    @Override
    public Mark getById(Integer id) {
        return repository.findById(id)
                .filter(Mark::getIsActive)
                .orElseThrow(() -> new RuntimeException("Khong tim thay diem voi ID: " + id));
    }

    @Override
    public Mark update(Integer id, Mark mark) {
        Mark existing = getById(id);
        existing.setScore(mark.getScore());
        existing.setNote(mark.getNote());
        existing.setScoreItemId(mark.getScoreItemId());
        return repository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        Mark mark = getById(id);
        mark.setIsActive(false);
        repository.save(mark);
    }
}