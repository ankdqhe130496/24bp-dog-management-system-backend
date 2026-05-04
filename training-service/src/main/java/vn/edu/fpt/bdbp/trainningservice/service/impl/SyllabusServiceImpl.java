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
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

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
    private final MessageUtil messageUtil;

    // Tạo mới một giáo trình huấn luyện kèm theo các thành phần điểm và tuần học
    @Override
    @Transactional
    public Syllabus createSyllabus(SyllabusRequest request, String username) {
        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SUBJECT_NOT_EXIST)));

        Syllabus syllabus = Mapper.toSyllabusEntity(request, subject);
        validateComponents(syllabus.getSyllabusComponents());
        syllabus.setVersion(1.0);
        syllabus.setCreateBy(username);
        syllabus.setCreateAt(DateUtil.now());
        syllabus.setActive(true);
        return  syllabusRepository.save(syllabus);
    }

    // Lấy danh sách toàn bộ các phiên bản giáo trình của một môn học
    @Override
    public List<Syllabus> getBySubject(Long subjectId) {
        return syllabusRepository.findBySubjectId(subjectId);
    }

    // Tìm kiếm chi tiết thông tin một giáo trình theo ID
    @Override
    public Syllabus getById(Long id) {
        return syllabusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(messageUtil.getMessage(MessageConstants.SYLLABUS_NOT_EXIST)));
    }

    // Cập nhật giáo trình bằng cách đóng phiên bản cũ và tạo ra một phiên bản mới tăng version
    @Override
    @Transactional
    public void updateSyllabus(Long id, SyllabusRequest request, String username) {
        Syllabus old = getById(id);
        old.setActive(false);
        syllabusRepository.save(old);
        Syllabus newVersion =  Mapper.toSyllabusEntity(request, old.getSubject());
        newVersion.setVersion(old.getVersion() + 1.0);
        newVersion.setCreateBy(username);
        newVersion.setCreateAt(DateUtil.now());
        newVersion.setActive(true);
        syllabusRepository.save(newVersion);
    }

    // Xóa bỏ một bản ghi giáo trình khỏi hệ thống
    @Override
    @Transactional
    public void deleteSyllabus(Long id) {
        Syllabus syllabus = getById(id);
        syllabusRepository.delete(syllabus);
    }

    // Kích hoạt một giáo trình làm bản chính thức cho môn học và hủy kích hoạt các bản còn lại
    @Override
    @Transactional
    public void activateSyllabus(Long id) {
        Syllabus syllabus = getById(id);
        List<Syllabus> list = syllabusRepository.findBySubjectId(syllabus.getSubject().getId());
        list.forEach(s -> s.setActive(false));
        syllabus.setActive(true);
        syllabusRepository.saveAll(list);
    }

    // Lấy danh sách giáo trình theo ID môn học
    @Override
    public List<Syllabus> getBySubjectId(Long subjectId) {
        return syllabusRepository.findBySubjectId(subjectId);
    }

    // Lấy danh sách các thành phần điểm của giáo trình và cấu trúc lại theo dạng cây (cha-con)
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

    // Truy xuất danh sách tất cả các giáo trình hiện có
    @Override
    public List<Syllabus> getAll() {
        return syllabusRepository.findAll();
    }

    // Truy xuất danh sách giáo trình có hỗ trợ phân trang và tìm kiếm
    @Override
    public Page<Syllabus> getAll(String search, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        if (search != null && !search.trim().isEmpty()) {
            return syllabusRepository.findAllAndSearch(search, pageable);
        }
        return syllabusRepository.findAll(pageable);
    }

    // Kiểm tra tổng trọng số của các thành phần điểm phải bằng 100% (1.0)
    private void validateComponents(List<SyllabusComponent> components) {
        double total = components.stream()
                .mapToDouble(SyllabusComponent::getWeight)
                .sum();

        if (Math.abs(total - 1.0) > 0.0001) {
            throw new RuntimeException(messageUtil.getMessage(MessageConstants.COMPONET_WEIGHT_TOTAL));
        }
    }

    // Chuyển đổi dữ liệu yêu cầu thành cấu trúc cây thực thể cho các thành phần điểm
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

    // Khởi tạo đối tượng thực thể tiết học (Slot) từ dữ liệu yêu cầu
    private Slot buildSlot(SlotRequest req, SyllabusWeek week) {
        Slot slot = new Slot();
        slot.setTitle(req.getTitle());
        slot.setDuration(req.getDuration());
        slot.setSlotOrder(req.getSlotOrder());
        slot.setWeek(week);
        return slot;
    }

    // Khởi tạo đối tượng tuần huấn luyện và gắn các tiết học tương ứng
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