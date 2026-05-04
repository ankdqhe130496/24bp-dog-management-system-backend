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
import vn.edu.fpt.bdbp.trainningservice.dto.ClassRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.ClassResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.*;
import vn.edu.fpt.bdbp.trainningservice.repository.*;
import vn.edu.fpt.bdbp.trainningservice.service.ClassService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClassServiceImpl implements ClassService {

    private final ClassRepository classRepository;
    private final SemesterRepository semesterRepository;
    private final MajorRepository majorRepository;
    private final TimetableRepository timetableRepository;
    private final MessageUtil messageUtil;
    private final SlotRepository slotRepository;

    // Tạo lớp học mới
    @Override
    @Transactional
    public ClassEntity createClass(ClassRequest request, String username) {
        Semester semester = semesterRepository.findById(request.getSemesterId())
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SEMESTER_NOT_EXIST)));

        Major major = null;
        if (request.getMajorId() != null) {
            major = majorRepository.findById(request.getMajorId())
                    .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.MAJOR_NOT_EXIST)));
        }

        if (classRepository.existsByClassCodeAndSemesterId(request.getClassCode(), request.getSemesterId())) {
            throw new BadRequestException("Mã lớp đã tồn tại trong kỳ này");
        }

        ClassEntity clazz = new ClassEntity();
        clazz.setClassCode(request.getClassCode());
        clazz.setName(request.getName());
        clazz.setSemester(semester);
        clazz.setMajor(major);
        clazz.setMaxStudents(request.getMaxStudents());
        clazz.setTeacherName(request.getTeacherName());
        clazz.setStartDate(request.getStartDate());
        clazz.setEndDate(request.getEndDate());
        clazz.setActive(true);
        clazz.setCreateBy(username);
        clazz.setCreateAt(DateUtil.now());

        return classRepository.save(clazz);
    }

    // Cập nhật thông tin lớp học
    @Override
    @Transactional
    public void updateClass(Long id, ClassRequest request, String username) {
        ClassEntity clazz = classRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Lớp không tồn tại"));

        if (!clazz.getClassCode().equals(request.getClassCode())) {
            if (classRepository.existsByClassCodeAndSemesterId(request.getClassCode(), request.getSemesterId())) {
                throw new BadRequestException("Mã lớp đã tồn tại trong kỳ này");
            }
        }

        if (request.getMajorId() != null) {
            Major major = majorRepository.findById(request.getMajorId())
                    .orElseThrow(() -> new BadRequestException("Chuyên ngành không tồn tại"));
            clazz.setMajor(major);
        }

        clazz.setClassCode(request.getClassCode());
        clazz.setName(request.getName());
        clazz.setTeacherName(request.getTeacherName());
        clazz.setMaxStudents(request.getMaxStudents());

        clazz.setUpdateBy(username);
        clazz.setUpdateAt(DateUtil.now());

        classRepository.save(clazz);
    }

    // Ngưng hoạt động (xóa mềm) lớp học
    @Override
    @Transactional
    public void deleteClass(Long id) {
        ClassEntity clazz = classRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Lớp không tồn tại"));

        if (clazz.getDogCodes() != null && !clazz.getDogCodes().isEmpty()) {
            throw new BadRequestException("Lớp đang có học viên, không thể ngưng hoạt động!");
        }

        clazz.setActive(false);
        clazz.setUpdateAt(DateUtil.now());
        classRepository.save(clazz);
    }

    // Xếp học viên (chó) vào lớp học
    @Override
    @Transactional
    public void assignStudents(Long classId, List<String> dogCodes, String username) {
        ClassEntity clazz = classRepository.findById(classId)
                .orElseThrow(() -> new BadRequestException("Lớp không tồn tại"));

        for (String dogCode : dogCodes) {
            clazz.addDogCode(dogCode);
        }
        clazz.setUpdateBy(username);
        clazz.setUpdateAt(DateUtil.now());
        classRepository.save(clazz);
    }

    // Chuyển học viên giữa các lớp
    @Override
    @Transactional
    public void transferStudent(String dogCode, Long fromClassId, Long toClassId, String username) {
        ClassEntity fromClass = classRepository.findById(fromClassId)
                .orElseThrow(() -> new BadRequestException("Lớp nguồn không tồn tại"));

        ClassEntity toClass = classRepository.findById(toClassId)
                .orElseThrow(() -> new BadRequestException("Lớp đích không tồn tại"));

        if (!fromClass.getDogCodes().contains(dogCode)) {
            throw new BadRequestException("Sinh viên không thuộc lớp nguồn");
        }

        fromClass.removeDogCode(dogCode);
        toClass.addDogCode(dogCode);

        fromClass.setUpdateBy(username);
        fromClass.setUpdateAt(DateUtil.now());
        toClass.setUpdateBy(username);
        toClass.setUpdateAt(DateUtil.now());

        classRepository.save(fromClass);
        classRepository.save(toClass);
    }

    // Thêm lịch học cho một lớp
    @Override
    @Transactional
    public void addTimetableToClass(Long classId, TimetableRequest request, String username) {
        ClassEntity clazz = classRepository.findById(classId)
                .orElseThrow(() -> new BadRequestException("Lớp không tồn tại"));

        TimetableEntry entry = new TimetableEntry();
        entry.setDate(request.getDate());
        entry.setStartTime(request.getStartTime());
        entry.setEndTime(request.getEndTime());
        entry.setSlotIndex(request.getSlotIndex());
        entry.setSubjectName(request.getSubjectName());
        entry.setTeacher(request.getTeacher() != null ? request.getTeacher() : clazz.getTeacherName());
        entry.setLocation(request.getLocation());
        entry.setNote(request.getNote());
        entry.setSemester(clazz.getSemester());

        if (request.getSyllabusSlotId() != null) {
            Slot slot = slotRepository.findById(request.getSyllabusSlotId())
                    .orElseThrow(() -> new BadRequestException("Slot không tồn tại"));
            entry.setSyllabusSlot(slot);
        }

        entry.addClass(clazz);
        timetableRepository.save(entry);
    }

    // Thêm lịch học cho nhiều lớp cùng lúc
    @Transactional
    @Override
    public void addTimetableToClasses(List<Long> classIds, List<TimetableRequest> requests, String username) {
        if (requests == null || requests.isEmpty()) {
            throw new BadRequestException("Danh sách lớp và thông tin chi tiết không được trống");
        }

        Slot slot = null;
        Long syllabusSlotId = requests.get(0).getSyllabusSlotId();
        if (syllabusSlotId != null) {
            slot = slotRepository.findById(syllabusSlotId)
                    .orElseThrow(() -> new BadRequestException("Slot không tồn tại"));
        }

        for (TimetableRequest req : requests) {
            ClassEntity clazz = classRepository.findById(req.getClassId())
                    .orElseThrow(() -> new BadRequestException("Lớp không tồn tại ID: " + req.getClassId()));

            TimetableEntry entry = new TimetableEntry();
            entry.setDate(req.getDate());
            entry.setStartTime(req.getStartTime());
            entry.setEndTime(req.getEndTime());
            entry.setSlotIndex(req.getSlotIndex());
            entry.setSubjectName(req.getSubjectName());
            entry.setTeacher(req.getTeacher() != null && !req.getTeacher().isBlank()
                    ? req.getTeacher() : clazz.getTeacherName());
            entry.setLocation(req.getLocation());

            entry.setNote(req.getNote());
            entry.setSemester(clazz.getSemester());
            entry.setSyllabusSlot(slot);

            entry.addClass(clazz);
            timetableRepository.save(entry);
        }
    }

    // Lấy danh sách lớp học theo kỳ học và chuyên ngành
    @Override
    public List<ClassResponse> getClassesBySemesterAndMajor(Long semesterId, Long majorId) {
        return classRepository.findBySemesterIdAndMajorId(semesterId, majorId)
                .stream()
                .map(Mapper::toClassResponse)
                .toList();
    }

    // Lấy danh sách lớp học phân trang theo kỳ học và chuyên ngành
    @Override
    public Page<ClassResponse> getClassesBySemesterAndMajor(Long semesterId, Long majorId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("classCode").ascending());
        return classRepository.findBySemesterIdAndMajorId(semesterId, majorId, pageable)
                .map(Mapper::toClassResponse);
    }

    // Lấy thông tin lớp học theo ID
    @Override
    public ClassResponse getById(Long id) {
        ClassEntity clazz = classRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Lớp không tồn tại"));
        return Mapper.toClassResponse(clazz);
    }

    // Lấy tất cả lớp học thuộc một kỳ học
    @Override
    public List<ClassResponse> getClassesBySemester(Long semesterId) {
        return classRepository.findBySemesterId(semesterId)
                .stream()
                .map(Mapper::toClassResponse)
                .toList();
    }
}