package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.DogMeasurementCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogMeasurementResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.DogMeasurementService;

import java.util.List;

/**
 * Đo lường chó (cân/cao) — thay cho API weights cũ.
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs/{dogCode}/measurements")
@RequiredArgsConstructor
public class DogMeasurementController {

    private final DogMeasurementService dogMeasurementService;

    @PostMapping
    public ResponseEntity<ApiResponse<DogMeasurementResponseDto>> addMeasurement(
            @PathVariable String dogCode,
            @Valid @RequestBody DogMeasurementCreateDto dto) {
        DogMeasurementResponseDto created = dogMeasurementService.addMeasurement(dogCode, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DogMeasurementResponseDto>>> getMeasurements(
            @PathVariable String dogCode) {
        return ResponseEntity.ok(ApiResponse.success(dogMeasurementService.getMeasurementsByDogCode(dogCode)));
    }
}
