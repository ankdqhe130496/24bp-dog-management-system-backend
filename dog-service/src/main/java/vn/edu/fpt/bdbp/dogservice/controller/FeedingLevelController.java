package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelUpdateDto;
import vn.edu.fpt.bdbp.dogservice.service.FeedingLevelService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs/feeding-levels")
@RequiredArgsConstructor
public class FeedingLevelController {

    private final FeedingLevelService feedingLevelService;

    /**
     * Get all feeding levels.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponseDto<FeedingLevelResponseDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(feedingLevelService.getAll(), page, size)));
    }

    /**
     * Get feeding level details by id.
     */
    @GetMapping("/{feedingLevelId}")
    public ResponseEntity<ApiResponse<FeedingLevelResponseDto>> getById(@PathVariable Long feedingLevelId) {
        return ResponseEntity.ok(ApiResponse.success(feedingLevelService.getById(feedingLevelId)));
    }

    /**
     * Create a new feeding level.
     */
    @PostMapping
    public ResponseEntity<ApiResponse<FeedingLevelResponseDto>> create(@Valid @RequestBody FeedingLevelCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(feedingLevelService.create(dto)));
    }

    /**
     * Update feeding level information by id.
     */
    @PutMapping("/{feedingLevelId}")
    public ResponseEntity<ApiResponse<FeedingLevelResponseDto>> update(
            @PathVariable Long feedingLevelId,
            @Valid @RequestBody FeedingLevelUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(feedingLevelService.update(feedingLevelId, dto)));
    }

    /**
     * Delete feeding level by id.
     */
    @DeleteMapping("/{feedingLevelId}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long feedingLevelId) {
        feedingLevelService.delete(feedingLevelId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
