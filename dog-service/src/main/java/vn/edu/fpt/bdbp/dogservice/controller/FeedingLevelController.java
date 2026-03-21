package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelUpdateDto;
import vn.edu.fpt.bdbp.dogservice.service.FeedingLevelService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/dogs/feeding-levels")
@RequiredArgsConstructor
public class FeedingLevelController {

    private final FeedingLevelService feedingLevelService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<FeedingLevelResponseDto>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(feedingLevelService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FeedingLevelResponseDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(feedingLevelService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<FeedingLevelResponseDto>> create(@Valid @RequestBody FeedingLevelCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(feedingLevelService.create(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<FeedingLevelResponseDto>> update(
            @PathVariable Long id,
            @Valid @RequestBody FeedingLevelUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(feedingLevelService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        feedingLevelService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
