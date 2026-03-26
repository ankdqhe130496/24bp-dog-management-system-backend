package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.dto.RescheduleRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotResponse;

public interface SlotService {
    SlotResponse create(SlotRequest req);
    SlotResponse moveSlot(Long slotId, Long newWeekId);
    SlotResponse reschedule(Long slotId, RescheduleRequest req);
    SlotResponse cancel(Long slotId);
    SlotResponse get(Long id);
}
