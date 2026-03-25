package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingStatusCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingStatusResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingStatusUpdateDto;
import vn.edu.fpt.bdbp.dogservice.service.BreedingStatusService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/dogs/breeding-statuses")
@RequiredArgsConstructor
public class BreedingStatusController {

    private final BreedingStatusService breedingStatusService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<BreedingStatusResponseDto>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(breedingStatusService.getAll()));
    }

    @GetMapping("/{breedingStatusId}")
    public ResponseEntity<ApiResponse<BreedingStatusResponseDto>> getById(@PathVariable Long breedingStatusId) {
        return ResponseEntity.ok(ApiResponse.success(breedingStatusService.getById(breedingStatusId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BreedingStatusResponseDto>> create(
            @Valid @RequestBody BreedingStatusCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(breedingStatusService.create(dto)));
    }

    @PutMapping("/{breedingStatusId}")
    public ResponseEntity<ApiResponse<BreedingStatusResponseDto>> update(
            @PathVariable Long breedingStatusId,
            @Valid @RequestBody BreedingStatusUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(breedingStatusService.update(breedingStatusId, dto)));
    }

    @DeleteMapping("/{breedingStatusId}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long breedingStatusId) {
        breedingStatusService.delete(breedingStatusId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

