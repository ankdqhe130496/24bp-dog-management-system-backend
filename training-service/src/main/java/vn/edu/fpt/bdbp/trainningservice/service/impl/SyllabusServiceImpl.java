package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.common.util.DateUtil;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusComponentRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusWeekRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.*;
import vn.edu.fpt.bdbp.trainningservice.repository.SubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SyllabusComponentRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SyllabusRepository;
import vn.edu.fpt.bdbp.trainningservice.service.SyllabusService;

import java.util.ArrayList;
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

        Syllabus syllabus = new Syllabus();
        syllabus.setTitle(request.getTitle());
        syllabus.setSubject(subject);
        syllabus.setCreateAt(DateUtil.now());
        syllabus.setCreateBy(username);
        syllabus.setVersion(1);
        syllabus.setActive(true);

        // 🔥 build tree component
        List<SyllabusComponent> components = new ArrayList<>();

        for (SyllabusComponentRequest compReq : request.getComponents()) {
            SyllabusComponent comp = buildComponentTree(compReq, null, syllabus);
            components.add(comp);
        }
        syllabus.setSyllabusComponents(components);
        // weeks giữ nguyên
        syllabus.getSyllabusWeeks().forEach(w -> w.setSyllabus(syllabus));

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

    private SyllabusComponent buildComponentTree(SyllabusComponentRequest request,
                                                 SyllabusComponent parent,
                                                 Syllabus syllabus) {

        SyllabusComponent entity = new SyllabusComponent();
        entity.setName(request.getName());
        entity.setWeight(request.getWeight());
        entity.setParent(parent);
        entity.setSyllabus(syllabus);

        List<SyllabusComponent> children = new ArrayList<>();

        if (request.getChildren() != null) {
            for (SyllabusComponentRequest childReq : request.getChildren()) {
                SyllabusComponent child = buildComponentTree(childReq, entity, syllabus);
                children.add(child);
            }
        }

        entity.setChildren(children);

        return entity;
    }

    private Slot buildSlot(SlotRequest req, SyllabusWeek week) {
        Slot slot = new Slot();

        slot.setTitle(req.getTitle());
        slot.setDuration(req.getDuration());
        slot.setSlotOrder(req.getSlotOrder());
        slot.setWeek(week);

        return slot;
    }

    private SyllabusWeek buildWeek(SyllabusWeekRequest req, Syllabus syllabus) {
        SyllabusWeek week = new SyllabusWeek();

        week.setWeekNumber(req.getWeekNumber());
        week.setSyllabus(syllabus);

        List<Slot> slots = new ArrayList<>();

        if (req.getSlots() != null && !req.getSlots().isEmpty()) {
            for (SlotRequest sReq : req.getSlots()) {
                slots.add(buildSlot(sReq, week));
            }
        }
        week.setSlots(slots);

        return week;
    }
}