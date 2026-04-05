package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusUpdateDto;
import vn.edu.fpt.bdbp.dogservice.service.DogStatusService;

import java.util.List;

/**
 * CRUD bảng tra cứu trạng thái chó (24dp_dms_dog_status).
 */
@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/dogs/statuses")
@RequiredArgsConstructor
public class DogStatusController {

    private final DogStatusService dogStatusService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<DogStatusResponseDto>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(dogStatusService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DogStatusResponseDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(dogStatusService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DogStatusResponseDto>> create(@Valid @RequestBody DogStatusCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(dogStatusService.create(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DogStatusResponseDto>> update(
            @PathVariable Long id,
            @Valid @RequestBody DogStatusUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(dogStatusService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        dogStatusService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
