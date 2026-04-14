package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementUpdateDto;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.AchievementService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;

@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs/{dogCode}/achievements")
@RequiredArgsConstructor
public class AchievementController {
    private final AchievementService achievementService;

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponseDto<AchievementResponseDto>>> list(
            @PathVariable String dogCode,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(achievementService.listByDogCode(dogCode), page, size)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AchievementResponseDto>> create(
            @PathVariable String dogCode,
            @Valid @RequestBody AchievementCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(achievementService.create(dogCode, dto)));
    }

    @PutMapping("/{achievementId}")
    public ResponseEntity<ApiResponse<AchievementResponseDto>> update(
            @PathVariable String dogCode,
            @PathVariable Long achievementId,
            @Valid @RequestBody AchievementUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(
                achievementService.update(dogCode, achievementId, dto)));
    }

    @DeleteMapping("/{achievementId}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable String dogCode,
            @PathVariable Long achievementId) {
        achievementService.delete(dogCode, achievementId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
