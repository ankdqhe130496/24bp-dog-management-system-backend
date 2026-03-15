package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.entity.TermSubject;
import vn.edu.fpt.bdbp.trainningservice.repository.TermSubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.service.TermSubjectService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TermSubjectServiceImpl implements TermSubjectService {

    private final TermSubjectRepository repository;

    @Override
    public List<TermSubject> getAll(String keyword, Integer termCode) {
        if (termCode != null) {
            return repository.findByTermCodeAndIsActiveTrue(termCode);
        }

        if (keyword != null && !keyword.trim().isEmpty()) {
            try {
                Integer id = Integer.parseInt(keyword);
                return repository.findBySubjectIdAndIsActiveTrue(id);
            } catch (NumberFormatException e) {
                return List.of();
            }
        }

        return repository.findAllByIsActiveTrue();
    }

    @Override
    public TermSubject create(TermSubject entity) {
        entity.setIsActive(true);
        return repository.save(entity);
    }

    @Override
    public TermSubject update(Integer id, TermSubject request) {
        TermSubject existing = getById(id);
        existing.setSubjectId(request.getSubjectId());
        existing.setTermCode(request.getTermCode());
        existing.setWeight(request.getWeight());

        return repository.save(existing);
    }

    @Override
    public TermSubject getById(Integer id) {
        return repository.findById(id)
                .filter(TermSubject::getIsActive)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy môn học trong kỳ hoặc đã bị xóa"));
    }

    @Override
    public void delete(Integer id) {
        TermSubject entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy dữ liệu để xóa"));
        entity.setIsActive(false);
        repository.save(entity);
    }
}