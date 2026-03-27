package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.dto.RescheduleRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.Slot;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusWeek;
import vn.edu.fpt.bdbp.trainningservice.repository.SlotRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SyllabusWeekRepository;
import vn.edu.fpt.bdbp.trainningservice.service.SlotService;

@Service
@RequiredArgsConstructor
public class SlotServiceImpl implements SlotService {

    private final SlotRepository slotRepository;
    private final SyllabusWeekRepository weekRepository;

    @Override
    public Slot create(SlotRequest req) {
        SyllabusWeek week = weekRepository.findById(req.getWeekId())
                .orElseThrow(() -> new RuntimeException("Week not found"));

        Slot slot = new Slot();
        slot.setTitle(req.getTitle());
        slot.setSlotOrder(req.getSlotOrder());
        slot.setWeek(week);

        return slotRepository.save(slot);
    }

    @Override
    public Slot get(Long id) {
        return getSlot(id);
    }

    private Slot getSlot(Long id) {
        return slotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Slot not found"));
    }

}
