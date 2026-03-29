package vn.edu.fpt.bdbp.trainningservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.trainningservice.dto.RescheduleRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotResponse;
import vn.edu.fpt.bdbp.trainningservice.service.SlotService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

@RestController
@RequestMapping("/api/slots")
@RequiredArgsConstructor
public class SlotController {

    private final SlotService slotService;

    // ===== Tạo slot =====
    @PostMapping
    @PreAuthorize("hasAuthority('SLOT_CREATE')")
    public ResponseEntity<SlotResponse> create(@RequestBody SlotRequest req) {
        return ResponseEntity.ok(Mapper.toSlotResponse(slotService.create(req)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SLOT_VIEW')")
    public ResponseEntity<SlotResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(Mapper.toSlotResponse(slotService.get(id)));
    }
}