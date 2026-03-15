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

    private final MajorRepository majorRepository;

    @Override
    public Major create(Major major) {
        return majorRepository.save(major);
    }

    @Override
    public List<Major> getAll(String keyword) {

        if (keyword != null && !keyword.trim().isEmpty()) {
            return majorRepository.findByMajorNameContainingAndIsActiveTrueOrMajorCodeContainingAndIsActiveTrue(keyword ,keyword);
        }

        return majorRepository.findAllByIsActiveTrue();
    }
    @Override
    public Major getById(Integer id) {
        return majorRepository.findById(id)
                .filter(Major::getIsActive)
                .orElseThrow(() -> new RuntimeException("Major not found or inactive"));
    }

    @Override
    public Major update(Integer id, Major major) {
        Major existing = getById(id);
        existing.setMajorCode(major.getMajorCode());
        existing.setMajorName(major.getMajorName());
        existing.setDescription(major.getDescription());
        return majorRepository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        Major major = majorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Major not found"));
        major.setIsActive(false);
        majorRepository.save(major);
    }
}