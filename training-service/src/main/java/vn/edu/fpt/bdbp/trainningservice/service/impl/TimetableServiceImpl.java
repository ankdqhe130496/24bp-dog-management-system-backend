package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.entity.Slot;
import vn.edu.fpt.bdbp.trainningservice.entity.TimetableEntry;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SlotRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.TimetableRepository;
import vn.edu.fpt.bdbp.trainningservice.service.TimetableService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TimetableServiceImpl implements TimetableService {

    private final TimetableRepository timetableRepository;
    private final SemesterRepository semesterRepository;
    private final SlotRepository slotRepository;
    private final MessageUtil messageUtil;

    // Truy xuất danh sách toàn bộ lịch học thuộc một kỳ học cụ thể
    @Override
    public List<TimetableEntry> getBySemester(Long semesterId) {
        return timetableRepository.findBySemesterId(semesterId);
    }

    // Tạo mới một bản ghi lịch học sau khi kiểm tra tính hợp lệ của thời gian bắt đầu và kết thúc
    @Override
    public TimetableEntry create(Long semesterId, TimetableRequest req) {
        if (req.getStartTime().isAfter(req.getEndTime())) {
            throw new RuntimeException(messageUtil.getMessage(MessageConstants.TIMETABLE_START_BEFORE_END));
        }
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new RuntimeException(messageUtil.getMessage(MessageConstants.SEMESTER_NOT_EXIST)));

        Slot slot = slotRepository.findById(req.getSyllabusSlotId())
                .orElseThrow(() -> new RuntimeException(messageUtil.getMessage(MessageConstants.SLOT_NOT_EXIST)));

        TimetableEntry entry = new TimetableEntry();
        entry.setDate(req.getDate());
        entry.setStartTime(req.getStartTime());
        entry.setEndTime(req.getEndTime());
        entry.setSlotIndex(req.getSlotIndex());
        entry.setSubjectName(req.getSubjectName());
        entry.setTeacher(req.getTeacher());
        entry.setLocation(req.getLocation());
        entry.setNote(req.getNote());

        entry.setSemester(semester);
        entry.setSyllabusSlot(slot);

        return timetableRepository.save(entry);
    }

    // Cập nhật thông tin chi tiết cho một bản ghi lịch học hiện có dựa trên ID
    @Override
    public TimetableEntry update(Long id, TimetableRequest req) {
        TimetableEntry entry = timetableRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(messageUtil.getMessage(MessageConstants.TIMETABLE_NOT_EXIST)));

        entry.setDate(req.getDate());
        entry.setStartTime(req.getStartTime());
        entry.setEndTime(req.getEndTime());
        entry.setSlotIndex(req.getSlotIndex());
        entry.setSubjectName(req.getSubjectName());
        entry.setTeacher(req.getTeacher());
        entry.setLocation(req.getLocation());
        entry.setNote(req.getNote());

        if (req.getSyllabusSlotId() != null) {
            Slot slot = slotRepository.findById(req.getSyllabusSlotId())
                    .orElseThrow(() -> new RuntimeException(messageUtil.getMessage(MessageConstants.SLOT_NOT_EXIST)));
            entry.setSyllabusSlot(slot);
        }

        return timetableRepository.save(entry);
    }

    // Xóa bỏ một bản ghi lịch học cụ thể khỏi hệ thống theo ID
    @Override
    public void delete(Long id) {
        timetableRepository.deleteById(id);
    }
}