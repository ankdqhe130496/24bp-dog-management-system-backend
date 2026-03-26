package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.dto.RescheduleRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.Slot;
import vn.edu.fpt.bdbp.trainningservice.entity.SlotReschedule;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusWeek;
import vn.edu.fpt.bdbp.trainningservice.repository.SlotRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SlotRescheduleRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SyllabusWeekRepository;
import vn.edu.fpt.bdbp.trainningservice.service.SlotService;
import vn.edu.fpt.bdbp.trainningservice.util.SlotStatus;

@Service
@RequiredArgsConstructor
public class SlotServiceImpl implements SlotService {

    private final SlotRepository slotRepository;
    private final SyllabusWeekRepository weekRepository;
    private final SlotRescheduleRepository rescheduleRepository;

    public SlotResponse create(SlotRequest req) {
        SyllabusWeek week = weekRepository.findById(req.getWeekId())
                .orElseThrow(() -> new RuntimeException("Week not found"));

        Slot slot = new Slot();
        slot.setTitle(req.getTitle());
        slot.setStartTime(req.getStartTime());
        slot.setEndTime(req.getEndTime());
        slot.setSlotOrder(req.getSlotOrder());
        slot.setWeek(week);
        slot.setStatusEnum(SlotStatus.SCHEDULED);

        return map(slotRepository.save(slot));
    }

    public SlotResponse moveSlot(Long slotId, Long newWeekId) {
        Slot slot = getSlot(slotId);

        SyllabusWeek newWeek = weekRepository.findById(newWeekId)
                .orElseThrow(() -> new RuntimeException("Week not found"));

        slot.setWeek(newWeek);
        return map(slotRepository.save(slot));
    }

    public SlotResponse reschedule(Long slotId, RescheduleRequest req) {
        Slot slot = getSlot(slotId);

        // deactivate old reschedule nếu có
        rescheduleRepository.deactivateAllBySlotId(slotId);

        SlotReschedule rs = new SlotReschedule();
        rs.setSlot(slot);
        rs.setNewStartTime(req.getNewStartTime());
        rs.setNewEndTime(req.getNewEndTime());
        rs.setReason(req.getReason());
        rs.setActive(true);

        slot.setStatusEnum(SlotStatus.POSTPONED);

        rescheduleRepository.save(rs);
        return map(slotRepository.save(slot));
    }

    public SlotResponse cancel(Long slotId) {
        Slot slot = getSlot(slotId);
        slot.setStatusEnum(SlotStatus.CANCELLED);
        return map(slotRepository.save(slot));
    }

    public SlotResponse get(Long id) {
        Slot slot = getSlot(id);
        return map(slot);
    }

    private Slot getSlot(Long id) {
        return slotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Slot not found"));
    }

    // ===== Mapper =====
    private SlotResponse map(Slot slot) {
        SlotResponse res = new SlotResponse();
        res.setId(slot.getId());
        res.setTitle(slot.getTitle());
        res.setStatus(slot.getStatus());
        res.setStatusName(slot.getStatusEnum().name());
        res.setStartTime(slot.getStartTime());
        res.setEndTime(slot.getEndTime());

        rescheduleRepository.findBySlotIdAndActiveTrue(slot.getId())
                .ifPresent(rs -> {
                    res.setStartTime(rs.getNewStartTime());
                    res.setEndTime(rs.getNewEndTime());
                    res.setRescheduled(true);
                });

        return res;
    }


}
