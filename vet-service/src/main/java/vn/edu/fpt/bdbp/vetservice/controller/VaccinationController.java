package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.vetservice.entity.Vaccination;
import vn.edu.fpt.bdbp.vetservice.service.VaccinationService;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/vaccinations")
@RequiredArgsConstructor
public class VaccinationController {

    private final VaccinationService vaccinationService;

    @PostMapping
    @PreAuthorize("hasAuthority('VACCINATION_CREATE')")
    public ResponseEntity<ApiResponse<Vaccination>> create(@RequestBody Vaccination vaccination) {
        return ResponseEntity.ok(ApiResponse.success(vaccinationService.create(vaccination)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('VACCINATION_VIEW')")
    public ResponseEntity<ApiResponse<List<Vaccination>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(vaccinationService.getAll()));
    }

    @GetMapping("/dog/{dogCode}")
    @PreAuthorize("hasAuthority('VACCINATION_VIEW')")
    public ResponseEntity<ApiResponse<List<Vaccination>>> getByDogCode(@PathVariable String dogCode) {
        return ResponseEntity.ok(ApiResponse.success(vaccinationService.getByDogCode(dogCode)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('VACCINATION_VIEW')")
    public ResponseEntity<ApiResponse<Vaccination>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(vaccinationService.getById(id)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('VACCINATION_UPDATE')")
    public ResponseEntity<ApiResponse<Vaccination>> update(@PathVariable Integer id, @RequestBody Vaccination vaccination) {
        return ResponseEntity.ok(ApiResponse.success(vaccinationService.update(id, vaccination)));
    }
}