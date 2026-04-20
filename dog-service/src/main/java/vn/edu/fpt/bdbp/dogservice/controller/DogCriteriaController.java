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
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaUpdateScoreDto;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.DogCriteriaService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;

import java.util.List;

/**
 * API gán tiêu chí cho chó (theo dogCode, thống nhất với Photo/Weight).
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs/{dogCode}/criteria")
@RequiredArgsConstructor
public class DogCriteriaController {

    private final DogCriteriaService dogCriteriaService;

    /** Danh sách tiêu chí đã gán cho chó. */
    @GetMapping
    @PreAuthorize("hasAuthority('DOG_CRITERIA_VIEW')")
    public ResponseEntity<ApiResponse<PagedResponseDto<DogCriteriaResponseDto>>> getCriteriaByDogCode(
            @PathVariable String dogCode,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(dogCriteriaService.getCriteriaByDogCode(dogCode), page, size)));
    }

    /** Gán một tiêu chí cho chó (body: criteriaId). */
    @PostMapping
    @PreAuthorize("hasAuthority('DOG_CRITERIA_CREATE')")
    public ResponseEntity<ApiResponse<DogCriteriaResponseDto>> addCriteriaToDog(
            @PathVariable String dogCode,
            @Valid @RequestBody DogCriteriaCreateDto dto) {
        DogCriteriaResponseDto created = dogCriteriaService.addCriteriaToDog(dogCode, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }

    /** Cập nhật điểm (scoreScale) cho một bản ghi đã gán (id bảng nối). */
    @PatchMapping("/{dogCriteriaId}")
    @PreAuthorize("hasAuthority('DOG_CRITERIA_UPDATE')")
    public ResponseEntity<ApiResponse<DogCriteriaResponseDto>> updateScoreScale(
            @PathVariable String dogCode,
            @PathVariable Long dogCriteriaId,
            @Valid @RequestBody DogCriteriaUpdateScoreDto dto) {
        DogCriteriaResponseDto updated =
                dogCriteriaService.updateScoreScale(dogCode, dogCriteriaId, dto);
        return ResponseEntity.ok(ApiResponse.success(updated));
    }

    /** Bỏ gán tiêu chí khỏi chó (dogCriteriaId là id bản ghi bảng nối). */
    @DeleteMapping("/{dogCriteriaId}")
    @PreAuthorize("hasAuthority('DOG_CRITERIA_DELETE')")
    public ResponseEntity<ApiResponse<Void>> removeCriteriaFromDog(
            @PathVariable String dogCode,
            @PathVariable Long dogCriteriaId) {
        dogCriteriaService.removeCriteriaFromDog(dogCode, dogCriteriaId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
