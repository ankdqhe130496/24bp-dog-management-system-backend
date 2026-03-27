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

import java.util.List;

@Service
@RequiredArgsConstructor
public class TimetableServiceImpl implements TimetableService {

    private final TimetableRepository timetableRepository;
    private final SemesterRepository semesterRepository;
    private final SlotRepository slotRepository;

    @Override
    public List<TimetableEntry> getBySemester(Long semesterId) {
        return timetableRepository.findBySemesterId(semesterId);
    }

    @Override
    public TimetableEntry create(Long semesterId, TimetableRequest req) {
        if (req.getStartTime().isAfter(req.getEndTime())) {
            throw new RuntimeException("Start time must be before end time");
        }
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new RuntimeException("Semester not found"));

        Slot slot = slotRepository.findById(req.getSyllabusSlotId())
                .orElseThrow(() -> new RuntimeException("Slot not found"));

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

    @Override
    public TimetableEntry update(Long id, TimetableRequest req) {
        TimetableEntry entry = timetableRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entry not found"));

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
                    .orElseThrow(() -> new RuntimeException("Slot not found"));
            entry.setSyllabusSlot(slot);
        }

        return timetableRepository.save(entry);
    }

    @Override
    public void delete(Long id) {
        timetableRepository.deleteById(id);
    }
}
