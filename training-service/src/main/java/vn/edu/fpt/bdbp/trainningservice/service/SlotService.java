package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.dto.SlotRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Slot;

public interface SlotService {
    Slot create(SlotRequest req);
    Slot get(Long id);
}
