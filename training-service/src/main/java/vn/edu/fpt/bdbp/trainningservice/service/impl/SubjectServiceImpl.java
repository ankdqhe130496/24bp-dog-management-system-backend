package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.NotFoundException;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.repository.SubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.service.SubjectService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository repository;

    @Override
    public Subject create(String name, boolean isCommon) {
        Subject s = new Subject();
        s.setName(name);
        s.setCommon(isCommon);
        return repository.save(s);
    }

    @Override
    public Subject update(Long id, String name, boolean isCommon) {
        Subject s = getOrThrow(id);
        s.setName(name);
        s.setCommon(isCommon);
        return repository.save(s);
    }

    @Override
    public void delete(Long id) {
        repository.delete(getOrThrow(id));
    }

    @Override
    public List<Subject> getAll() {
        return repository.findAll();
    }

    private Subject getOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Subject không tồn tại"));
    }


}