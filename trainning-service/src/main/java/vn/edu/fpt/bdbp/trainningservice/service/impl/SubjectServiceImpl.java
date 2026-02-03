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
    private final SubjectRepository subjectRepository;
    @Override
    public List<SubjectDTO> getAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(s -> new SubjectDTO(
                        s.getId(),
                        s.getSubjectCode(),
                        s.getSubjectName(),
                        s.getIsRequired(),
                        s.getMajorCode(),
                        s.getDescription(),
                        s.getIsActive(),
                        s.getMajorName()
                ))
                .toList();
    }

    @Override
    public SubjectDTO createSubject(SubjectDTO dto) {
        Subject entity = new Subject();
        entity.setSubjectCode(dto.getSubjectCode());
        entity.setSubjectName(dto.getSubjectName());
        entity.setIsRequired(dto.getIsRequired());
        entity.setIsActive(dto.getIsActive());
        entity.setDescription(dto.getDescription());
        entity.setMajorCode(dto.getMajorCode());
        entity.setMajorName(dto.getMajorName());
        subjectRepository.save(entity);
        dto.setId(entity.getId());
        dto.setIsActive(entity.getIsActive());
        dto.setDescription(entity.getDescription());
        dto.setMajorName(entity.getMajorName());

        return dto;
    }

    @Override
    public SubjectDTO updateSubject(Integer id, SubjectDTO dto) {
        Subject subjectEntity = subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Khong tim thay mon hoc"));

        subjectEntity.setSubjectCode(dto.getSubjectCode());
        subjectEntity.setSubjectName(dto.getSubjectName());
        subjectEntity.setIsRequired(dto.getIsRequired());
        subjectEntity.setMajorCode(dto.getMajorCode());
        subjectEntity.setDescription(dto.getDescription());
        subjectEntity.setIsActive(dto.getIsActive());
        subjectEntity.setMajorName(dto.getMajorName());
        subjectRepository.save(subjectEntity);
        dto.setId(id);
        return dto;
    }
    @Override
    public void deleteSubject(Integer id) {
        subjectRepository.deleteById(id);
    }
}
