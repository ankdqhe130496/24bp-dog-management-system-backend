package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaUpdateScoreDto;
import vn.edu.fpt.bdbp.dogservice.service.DogCriteriaService;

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
    public ResponseEntity<ApiResponse<List<DogCriteriaResponseDto>>> getCriteriaByDogCode(
            @PathVariable String dogCode) {
        return ResponseEntity.ok(ApiResponse.success(dogCriteriaService.getCriteriaByDogCode(dogCode)));
    }

    /** Gán một tiêu chí cho chó (body: criteriaId). */
    @PostMapping
    public ResponseEntity<ApiResponse<DogCriteriaResponseDto>> addCriteriaToDog(
            @PathVariable String dogCode,
            @Valid @RequestBody DogCriteriaCreateDto dto) {
        DogCriteriaResponseDto created = dogCriteriaService.addCriteriaToDog(dogCode, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }

    /** Cập nhật điểm (scoreScale) cho một bản ghi đã gán (id bảng nối). */
    @PatchMapping("/{dogCriteriaId}")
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
    public ResponseEntity<ApiResponse<Void>> removeCriteriaFromDog(
            @PathVariable String dogCode,
            @PathVariable Long dogCriteriaId) {
        dogCriteriaService.removeCriteriaFromDog(dogCode, dogCriteriaId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
