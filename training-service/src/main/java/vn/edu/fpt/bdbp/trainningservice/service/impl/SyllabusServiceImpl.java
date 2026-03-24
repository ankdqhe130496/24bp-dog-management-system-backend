package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.common.util.DateUtil;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.entity.Syllabus;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusComponent;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusWeek;
import vn.edu.fpt.bdbp.trainningservice.repository.SubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SyllabusComponentRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SyllabusRepository;
import vn.edu.fpt.bdbp.trainningservice.service.SyllabusService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SyllabusServiceImpl implements SyllabusService {

    private final SyllabusRepository syllabusRepository;
    private final SubjectRepository subjectRepository;
    private final SyllabusComponentRepository syllabusComponentRepository;

    @Override
    @Transactional
    public void createSyllabus(SyllabusRequest request, String username) {
        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new BadRequestException("Subject không tồn tại"));
        Syllabus syllabus = Mapper.toSyllabusEntity(request, subject);
        syllabus.setCreateAt(DateUtil.now());
        syllabus.setCreateBy(username);
        syllabus.setVersion(1);
        syllabus.setActive(true);
        syllabus.getSyllabusComponents().forEach(c -> c.setSyllabus(syllabus));
        syllabus.getSyllabusWeeks().forEach(c -> c.setSyllabus(syllabus));
        syllabusRepository.save(syllabus);
    }

    @Override
    public List<Syllabus> getBySubject(Long subjectId) {
        return syllabusRepository.findBySubjectId(subjectId);
    }

    @Override
    public Syllabus getById(Long id) {
        return syllabusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Syllabus not found"));
    }

    @Override
    @Transactional
    public void updateSyllabus(Long id, Syllabus request, String username) {

        Syllabus old = getById(id);

        // versioning: tạo bản mới
        Syllabus newVersion = new Syllabus();
        newVersion.setTitle(request.getTitle());
        newVersion.setDescription(request.getDescription());
        newVersion.setObjectives(request.getObjectives());
        newVersion.setAssessment(request.getAssessment());
        newVersion.setSubject(old.getSubject());

        newVersion.setVersion(old.getVersion() + 1);
        newVersion.setActive(false);
        newVersion.setUpdateBy(username);
        newVersion.setUpdateAt(DateUtil.now());

        validateComponents(request.getSyllabusComponents());

        List<SyllabusComponent> components = request.getSyllabusComponents();
        components.forEach(c -> c.setSyllabus(newVersion));
        newVersion.setSyllabusComponents(components);
        List<SyllabusWeek> weeks = request.getSyllabusWeeks();
        weeks.forEach(c -> c.setSyllabus(newVersion));
        newVersion.setSyllabusWeeks(weeks);
        syllabusRepository.save(newVersion);
    }

    @Override
    @Transactional
    public void deleteSyllabus(Long id, String username) {
        Syllabus syllabus = getById(id);
        syllabusRepository.delete(syllabus);
    }

    @Override
    @Transactional
    public void activateSyllabus(Long id, String username) {

        Syllabus syllabus = getById(id);

        // deactivate tất cả syllabus khác của subject
        List<Syllabus> list = syllabusRepository.findBySubjectId(syllabus.getSubject().getId());
        list.forEach(s -> s.setActive(false));

        syllabus.setActive(true);
        syllabusRepository.saveAll(list);
    }

    @Override
    public List<Syllabus> getBySubjectId(Long subjectId) {
        return syllabusRepository.findBySubjectId(subjectId);
    }

    @Override
    public List<SyllabusComponent> getBySyllabusId(Long syllabusId) {
        return syllabusComponentRepository.findBySyllabusId(syllabusId);
    }

    // ===== PRIVATE =====

    private void validateComponents(List<SyllabusComponent> components) {
        double total = components.stream()
                .mapToDouble(SyllabusComponent::getWeight)
                .sum();

        if (Math.abs(total - 1.0) > 0.0001) {
            throw new RuntimeException("Total weight must be 1.0");
        }
    }
}