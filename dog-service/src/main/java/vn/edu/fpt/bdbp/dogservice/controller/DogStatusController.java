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
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusUpdateDto;
import vn.edu.fpt.bdbp.dogservice.service.DogStatusService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;

import java.util.List;

/**
 * CRUD bảng tra cứu trạng thái chó (24dp_dms_dog_status).
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs/statuses")
@RequiredArgsConstructor
public class DogStatusController {

    private final DogStatusService dogStatusService;

    @GetMapping
    @PreAuthorize("hasAuthority('DOG_STATUS_VIEW')")
    public ResponseEntity<ApiResponse<PagedResponseDto<DogStatusResponseDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(dogStatusService.getAll(), page, size)));
    }

    @GetMapping("/{dogStatusId}")
    @PreAuthorize("hasAuthority('DOG_STATUS_VIEW')")
    public ResponseEntity<ApiResponse<DogStatusResponseDto>> getById(@PathVariable("dogStatusId") Long dogStatusId) {
        return ResponseEntity.ok(ApiResponse.success(dogStatusService.getById(dogStatusId)));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('DOG_STATUS_CREATE')")
    public ResponseEntity<ApiResponse<DogStatusResponseDto>> create(@Valid @RequestBody DogStatusCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(dogStatusService.create(dto)));
    }

    @PutMapping("/{dogStatusId}")
    @PreAuthorize("hasAuthority('DOG_STATUS_UPDATE')")
    public ResponseEntity<ApiResponse<DogStatusResponseDto>> update(
            @PathVariable("dogStatusId") Long dogStatusId,
            @Valid @RequestBody DogStatusUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(dogStatusService.update(dogStatusId, dto)));
    }

    @DeleteMapping("/{dogStatusId}")
    @PreAuthorize("hasAuthority('DOG_STATUS_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("dogStatusId") Long dogStatusId) {
        dogStatusService.delete(dogStatusId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
