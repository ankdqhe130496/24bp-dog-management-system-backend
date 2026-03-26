package vn.edu.fpt.bdbp.trainningservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.trainningservice.dto.RescheduleRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotResponse;
import vn.edu.fpt.bdbp.trainningservice.service.SlotService;

@RestController
@RequestMapping("/api/slots")
@RequiredArgsConstructor
public class SlotController {

    private final SlotService slotService;

    // ===== Tạo slot =====
    @PostMapping
    public ResponseEntity<SlotResponse> create(@RequestBody SlotRequest req) {
        return ResponseEntity.ok(slotService.create(req));
    }

    // ===== Đổi tuần =====
    @PutMapping("/{id}/move")
    public ResponseEntity<SlotResponse> moveSlot(
            @PathVariable Long id,
            @RequestParam Long newWeekId
    ) {
        return ResponseEntity.ok(slotService.moveSlot(id, newWeekId));
    }

    // ===== Hoãn slot (reschedule) =====
    @PutMapping("/{id}/reschedule")
    public ResponseEntity<SlotResponse> reschedule(
            @PathVariable Long id,
            @RequestBody RescheduleRequest req
    ) {
        return ResponseEntity.ok(slotService.reschedule(id, req));
    }

    // ===== Cancel slot =====
    @PutMapping("/{id}/cancel")
    public ResponseEntity<SlotResponse> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(slotService.cancel(id));
    }

    // ===== Get =====
    @GetMapping("/{id}")
    public ResponseEntity<SlotResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(slotService.get(id));
    }
}