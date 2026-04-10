package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.trainningservice.dto.RescheduleRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.Slot;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.SlotService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;
import vn.edu.fpt.bdbp.trainningservice.util.TrainingServiceUtil;

@RestController
@RequestMapping("/api/slots")
@RequiredArgsConstructor
public class SlotController {

    private final SlotService slotService;
    private final HistoryLogService historyClient;
    private final MessageUtil messageUtil;

    @PostMapping
    @PreAuthorize("hasAuthority('SLOT_CREATE')")
    public ResponseEntity<SlotResponse> create(
            @RequestBody SlotRequest req,
            HttpServletRequest httpServletRequest
    ) {
        String username = TrainingServiceUtil.getUsername(httpServletRequest);
        Slot slot = slotService.create(req);
        historyClient.log(
                username,
                "SLOT_CREATE",
                messageUtil.getMessage(MessageConstants.SLOT_CREATE_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SLOT_CREATE_SUCCESS));
        return ResponseEntity.ok(Mapper.toSlotResponse(slot));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SLOT_VIEW')")
    public ResponseEntity<SlotResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(Mapper.toSlotResponse(slotService.get(id)));
    }
}