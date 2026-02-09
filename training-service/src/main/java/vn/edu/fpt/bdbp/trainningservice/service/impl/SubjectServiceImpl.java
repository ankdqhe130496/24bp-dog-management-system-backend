package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectDTO;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.repository.SubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.service.SubjectService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository repository;

    @Override
    public Subject create(Subject subject) {
        if (subject.getIsActive() == null) {
            subject.setIsActive(true);
        }
        return repository.save(subject);
    }

    @Override
    public List<Subject> getAll() {
        return repository.findAll();
    }

    @Override
    public Subject getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy môn học với ID: " + id));
    }

    @Override
    public Subject update(Integer id, Subject subject) {
        Subject existingSubject = getById(id);
        existingSubject.setSubjectName(subject.getSubjectName());
        existingSubject.setSubjectCode(subject.getSubjectCode());
        existingSubject.setDescription(subject.getDescription());
        existingSubject.setMajorCode(subject.getMajorCode());
        existingSubject.setMajorName(subject.getMajorName());
        existingSubject.setIsRequired(subject.getIsRequired());
        if (subject.getIsActive() != null) {
            existingSubject.setIsActive(subject.getIsActive());
        }
        return repository.save(existingSubject);
    }

    @Override
    public void delete(Integer id) {
        Subject existingSubject = getById(id);
        existingSubject.setIsActive(false);
        repository.save(existingSubject);
    }
    @Override
    public Page<Subject> search(String keyword, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return repository.findAll(pageable);
        }
        return repository.findBySubjectCodeContainingIgnoreCaseOrSubjectNameContainingIgnoreCase(
                keyword, keyword, pageable);
    }
}