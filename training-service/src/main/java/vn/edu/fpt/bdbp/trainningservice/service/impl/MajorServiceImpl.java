package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import vn.edu.fpt.bdbp.trainningservice.repository.MajorRepository;
import vn.edu.fpt.bdbp.trainningservice.service.MajorService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MajorServiceImpl implements MajorService {

    private final MajorRepository repository;

    @Override
    public Major create(Major major) {
        return repository.save(major);
    }

    @Override
    public List<Major> getAll() {
        return repository.findAll();
    }

    @Override
    public Major getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Khong tim thay chuyen nganh ID: " + id));
    }

    @Override
    public Major update(Integer id, Major major) {
        Major existing = getById(id);
        existing.setMajorCode(major.getMajorCode());
        existing.setMajorName(major.getMajorName());
        existing.setDescription(major.getDescription());
        return repository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public Page<Major> search(String keyword, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return repository.findAll(pageable);
        }
        return repository.findByMajorCodeContainingIgnoreCaseOrMajorNameContainingIgnoreCase(
                keyword, keyword, pageable);
    }
}