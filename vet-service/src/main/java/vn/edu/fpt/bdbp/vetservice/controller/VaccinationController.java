package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.vetservice.entity.Vaccination;
import vn.edu.fpt.bdbp.vetservice.service.VaccinationService;

import java.util.List;

@RestController
@RequestMapping("/api/vaccinations")
@RequiredArgsConstructor
public class VaccinationController {

    private final VaccinationService vaccinationService;

    @PostMapping
    public ResponseEntity<ApiResponse<Vaccination>> create(@RequestBody Vaccination vaccination) {
        return ResponseEntity.ok(ApiResponse.success(
                vaccinationService.create(vaccination)
        ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Vaccination>> update(
            @PathVariable Integer id,
            @RequestBody Vaccination vaccination) {

        return ResponseEntity.ok(ApiResponse.success(
                vaccinationService.update(id, vaccination)
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Vaccination>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(
                vaccinationService.getById(id)
        ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Vaccination>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(
                vaccinationService.getAll()
        ));
    }

    @GetMapping("/dog/{dogCode}")
    public ResponseEntity<ApiResponse<List<Vaccination>>> getByDogCode(
            @PathVariable String dogCode) {

        return ResponseEntity.ok(ApiResponse.success(
                vaccinationService.getByDogCode(dogCode)
        ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        vaccinationService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}