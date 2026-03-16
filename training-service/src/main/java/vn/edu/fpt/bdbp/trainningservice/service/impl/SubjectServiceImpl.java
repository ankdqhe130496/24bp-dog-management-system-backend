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

    private final SubjectRepository subjectRepository;

    @Override
    public Subject getById(Integer id) {
        return subjectRepository.findById(id)
                .filter(Subject::getIsActive)
                .orElseThrow(() -> new RuntimeException("Subject not found or has been deleted"));
    }

    @Override
    public Subject create(Subject subject) {
        if (subject.getIsActive() == null) {
            subject.setIsActive(true);
        }
        return subjectRepository.save(subject);
    }

    @Override
    public List<Subject> getAll(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {

            return subjectRepository.findBySubjectNameContainingAndIsActiveTrue(keyword);
        }
        return subjectRepository.findAllByIsActiveTrue();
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
        return subjectRepository.save(existingSubject);
    }

    @Override
    public void delete(Integer id) {
        Subject existingSubject = getById(id);
        existingSubject.setIsActive(false);
        subjectRepository.save(existingSubject);
    }

}