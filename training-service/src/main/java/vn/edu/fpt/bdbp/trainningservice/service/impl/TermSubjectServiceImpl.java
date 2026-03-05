package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.dto.TermSubjectDTO;
import vn.edu.fpt.bdbp.trainningservice.entity.TermSubject;
import vn.edu.fpt.bdbp.trainningservice.repository.TermSubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.service.TermSubjectService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class TermSubjectServiceImpl implements  TermSubjectService{
    private final TermSubjectRepository repository;

    @Override
    public List<TermSubjectDTO> getAll() {
        return repository.findAll().stream()
                .map(entity -> TermSubjectDTO.builder()
                        .id(entity.getId())
                        .subjectId(entity.getSubjectId())
                        .termCode(entity.getTermCode())
                        .weight(entity.getWeight())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public TermSubjectDTO create(TermSubjectDTO dto) {
        TermSubject entity = new TermSubject();
        entity.setSubjectId(dto.getSubjectId());
        entity.setTermCode(dto.getTermCode());
        entity.setWeight(dto.getWeight());

        TermSubject saved = repository.save(entity);
        dto.setId(saved.getId());
        return dto;
    }

    @Override
    public TermSubjectDTO update(Integer id, TermSubjectDTO dto) {
        TermSubject entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy môn học trong khóa này"));

        entity.setSubjectId(dto.getSubjectId());
        entity.setTermCode(dto.getTermCode());
        entity.setWeight(dto.getWeight());

        repository.save(entity);
        dto.setId(id);
        return dto;
    }

    @Override
    public TermSubjectDTO getById(Integer id) {
        TermSubject entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy dữ liệu"));
        return TermSubjectDTO.builder()
                .id(entity.getId())
                .subjectId(entity.getSubjectId())
                .termCode(entity.getTermCode())
                .weight(entity.getWeight())
                .build();
    }
    @Override
    public List<TermSubjectDTO> getByTermCode(Integer termCode) {
        return repository.findByTermCode(termCode).stream()
                .map(entity -> TermSubjectDTO.builder()
                        .id(entity.getId())
                        .subjectId(entity.getSubjectId())
                        .termCode(entity.getTermCode())
                        .weight(entity.getWeight())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
