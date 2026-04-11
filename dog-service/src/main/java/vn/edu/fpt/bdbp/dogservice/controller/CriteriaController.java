package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaUpdateDto;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.CriteriaService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;

import java.util.List;

/**
 * API danh mục tiêu chí đánh giá (Criteria).
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX +  "/dogs/criteria")
@RequiredArgsConstructor
public class CriteriaController {

    private final CriteriaService criteriaService;

    /** Lấy tất cả tiêu chí. */
    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponseDto<CriteriaResponseDto>>> getAllCriteria(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(criteriaService.getAllCriteria(), page, size)));
    }

    /** Lấy chi tiết một tiêu chí theo id. */
    @GetMapping("/{criteriaId}")
    public ResponseEntity<ApiResponse<CriteriaResponseDto>> getCriteriaById(@PathVariable Long criteriaId) {
        return ResponseEntity.ok(ApiResponse.success(criteriaService.getByCriteriaId(criteriaId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CriteriaResponseDto>> create(@Valid @RequestBody CriteriaCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(criteriaService.create(dto)));
    }

    @PutMapping("/{criteriaId}")
    public ResponseEntity<ApiResponse<CriteriaResponseDto>> update(
            @PathVariable Long criteriaId,
            @Valid @RequestBody CriteriaUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(criteriaService.update(criteriaId, dto)));
    }

    @DeleteMapping("/{criteriaId}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long criteriaId) {
        criteriaService.delete(criteriaId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
