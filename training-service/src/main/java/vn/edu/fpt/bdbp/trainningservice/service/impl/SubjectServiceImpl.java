package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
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
        // Cập nhật các trường thông tin từ subject vào existingSubject
        existingSubject.setSubjectName(subject.getSubjectName());
        existingSubject.setSubjectCode(subject.getSubjectCode());
        // ... thêm các trường khác của Subject vào đây
        return repository.save(existingSubject);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}