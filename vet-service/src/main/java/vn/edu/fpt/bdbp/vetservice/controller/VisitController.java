package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.vetservice.entity.Visit;
import vn.edu.fpt.bdbp.vetservice.service.VisitService;

import java.util.List;

@RestController
@RequestMapping("/api/visits")
@RequiredArgsConstructor
public class VisitController {

    private final VisitService visitService;

    // 1. Lấy tất cả visit
    @GetMapping
    public ResponseEntity<List<Visit>> getAllVisits() {
        return ResponseEntity.ok(visitService.getAll());
    }

    // 2. Lấy visit theo id
    @GetMapping("/{id}")
    public ResponseEntity<Visit> getVisitById(@PathVariable Integer id) {
        return ResponseEntity.ok(visitService.getById(id));
    }

    // 3. Lấy visit theo medicalRecordId
    @GetMapping("/medical-record/{medicalRecordId}")
    public ResponseEntity<List<Visit>> getByMedicalRecordId(
            @PathVariable Integer medicalRecordId) {
        return ResponseEntity.ok(
                visitService.getByMedicalRecordId(medicalRecordId)
        );
    }

    // 4. Tạo visit mới
    @PostMapping
    public ResponseEntity<Visit> createVisit(@RequestBody Visit visit) {
        return ResponseEntity.ok(visitService.create(visit));
    }

    // 5. Update visit
    @PutMapping("/{id}")
    public ResponseEntity<Visit> updateVisit(
            @PathVariable Integer id,
            @RequestBody Visit visit) {
        return ResponseEntity.ok(visitService.update(id, visit));
    }

    // 6. Xóa visit
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVisit(@PathVariable Integer id) {
        visitService.delete(id);
        return ResponseEntity.noContent().build();
    }
}