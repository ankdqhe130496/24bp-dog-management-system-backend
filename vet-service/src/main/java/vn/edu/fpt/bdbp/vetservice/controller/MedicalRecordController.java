package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;
import vn.edu.fpt.bdbp.vetservice.service.MedicalRecordService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/medical-records")
@RequiredArgsConstructor
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    // Create medical record
    @PostMapping
    public ResponseEntity<MedicalRecord> create(@RequestBody MedicalRecord medicalRecord) {
        return new ResponseEntity<>(
                medicalRecordService.create(medicalRecord),
                HttpStatus.CREATED
        );
    }

    // Update medical record
    @PutMapping("/{id}")
    public ResponseEntity<MedicalRecord> update(
            @PathVariable Integer id,
            @RequestBody MedicalRecord medicalRecord) {
        return ResponseEntity.ok(
                medicalRecordService.update(id, medicalRecord)
        );
    }

    // Delete medical record
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        medicalRecordService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Get by id
    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecord> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(
                medicalRecordService.getById(id)

        );
    }

    // Get by code
    @GetMapping("/code/{code}")
    public ResponseEntity<MedicalRecord> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(
                medicalRecordService.getByCode(code)
        );
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<MedicalRecord>> getAll() {
        return ResponseEntity.ok(
                medicalRecordService.getAll()
        );
    }
    @GetMapping("/search")
    public List<MedicalRecord> search(
            @RequestParam(required = false) String code,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date,

            @RequestParam(required = false) String veterinarian
    ) {
        return medicalRecordService.search(code, date, veterinarian);
    }
}
