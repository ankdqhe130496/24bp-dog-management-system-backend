package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        syllabus.setVersion(1.0);
        syllabus.setCreateBy(username);
        syllabus.setCreateAt(DateUtil.now());
        syllabus.setActive(true);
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
    public void updateSyllabus(Long id, SyllabusRequest request, String username) {

        Syllabus old = getById(id);

        old.setActive(false);
        syllabusRepository.save(old);

        // ===== tạo version mới =====
        Syllabus newVersion =  Mapper.toSyllabusEntity(request, old.getSubject());
        List<Syllabus> list = syllabusRepository.findBySubjectId(request.getSubjectId());

        BigDecimal version = BigDecimal.valueOf(old.getVersion()).add(BigDecimal.ONE);
        BigDecimal step = new BigDecimal("0.001");

        while (syllabusRepository.existsBySubjectIdAndVersion(request.getSubjectId(), version)) {
            version = version.add(step);
        }

        newVersion.setVersion(version.doubleValue());
        newVersion.setCreateBy(username);
        newVersion.setCreateAt(DateUtil.now());
        newVersion.setActive(true);


        Syllabus news =  syllabusRepository.save(newVersion);
        activateSyllabus(news.getId(),username);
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
        List<SyllabusComponent> all = syllabusComponentRepository.findBySyllabusId(syllabusId);

        Map<Long, SyllabusComponent> map = new HashMap<>();
        for (SyllabusComponent c : all) {
            c.setChildren(new ArrayList<>());
            map.put(c.getId(), c);
        }
        List<SyllabusComponent> roots = new ArrayList<>();
        for (SyllabusComponent c : all) {
            if (c.getParent() != null) {
                SyllabusComponent parent = map.get(c.getParent().getId());
                if (parent != null) {
                    parent.getChildren().add(c);
                }
            } else {
                roots.add(c);
            }
        }
        return roots;
    }

    @Override
    public List<Syllabus> getAll() {
        return syllabusRepository.findAll();
    }
    @Override
    public Page<Syllabus> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return syllabusRepository.findAll(pageable);
    }

    // ===== PRIVATE =====

    private void validateComponents(List<SyllabusComponentRequest> components) {
        double total = components.stream()
                .mapToDouble(SyllabusComponentRequest::getWeight)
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