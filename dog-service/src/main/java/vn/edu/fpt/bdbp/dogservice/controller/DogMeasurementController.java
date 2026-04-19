package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.DogMeasurementCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogMeasurementResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.DogMeasurementService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;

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
    @PreAuthorize("hasAuthority('MEASUREMENT_CREATE')")
    public ResponseEntity<ApiResponse<DogMeasurementResponseDto>> addMeasurement(
            @PathVariable String dogCode,
            @Valid @RequestBody DogMeasurementCreateDto dto) {
        DogMeasurementResponseDto created = dogMeasurementService.addMeasurement(dogCode, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('MEASUREMENT_VIEW')")
    public ResponseEntity<ApiResponse<PagedResponseDto<DogMeasurementResponseDto>>> getMeasurements(
            @PathVariable String dogCode,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(dogMeasurementService.getMeasurementsByDogCode(dogCode), page, size)));
    }
}
