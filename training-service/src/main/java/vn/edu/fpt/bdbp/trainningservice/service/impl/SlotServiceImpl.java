package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Slot;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusWeek;
import vn.edu.fpt.bdbp.trainningservice.repository.SlotRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SyllabusWeekRepository;
import vn.edu.fpt.bdbp.trainningservice.service.SlotService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

@Service
@RequiredArgsConstructor
public class SlotServiceImpl implements SlotService {

    private final SlotRepository slotRepository;
    private final SyllabusWeekRepository weekRepository;
    private final MessageUtil messageUtil;

    // Tạo mới một tiết học (Slot) thuộc tuần huấn luyện trong giáo trình
    @Override
    public Slot create(SlotRequest req) {
        SyllabusWeek week = weekRepository.findById(req.getWeekId())
                .orElseThrow(() -> new RuntimeException(messageUtil.getMessage(MessageConstants.WEEK_NOT_EXIST)));

        Slot slot = new Slot();
        slot.setTitle(req.getTitle());
        slot.setSlotOrder(req.getSlotOrder());
        slot.setWeek(week);

        return slotRepository.save(slot);
    }

    // Truy xuất thông tin tiết học theo mã định danh (ID)
    @Override
    public Slot get(Long id) {
        return getSlot(id);
    }

    // Hàm hỗ trợ tìm kiếm tiết học trong cơ sở dữ liệu hoặc ném lỗi nếu không tồn tại
    private Slot getSlot(Long id) {
        return slotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(messageUtil.getMessage(MessageConstants.SLOT_NOT_EXIST)));
    }

}