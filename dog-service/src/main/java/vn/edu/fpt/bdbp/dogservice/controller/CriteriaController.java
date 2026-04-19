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
    @PreAuthorize("hasAuthority('CRITERIA_VIEW')")
    public ResponseEntity<ApiResponse<PagedResponseDto<CriteriaResponseDto>>> getAllCriteria(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(criteriaService.getAllCriteria(), page, size)));
    }

    /** Lấy chi tiết một tiêu chí theo id. */
    @GetMapping("/{criteriaId}")
    @PreAuthorize("hasAuthority('CRITERIA_VIEW')")
    public ResponseEntity<ApiResponse<CriteriaResponseDto>> getCriteriaById(@PathVariable Long criteriaId) {
        return ResponseEntity.ok(ApiResponse.success(criteriaService.getByCriteriaId(criteriaId)));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('CRITERIA_CREATE')")
    public ResponseEntity<ApiResponse<CriteriaResponseDto>> create(@Valid @RequestBody CriteriaCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(criteriaService.create(dto)));
    }

    @PutMapping("/{criteriaId}")
    @PreAuthorize("hasAuthority('CRITERIA_UPDATE')")
    public ResponseEntity<ApiResponse<CriteriaResponseDto>> update(
            @PathVariable Long criteriaId,
            @Valid @RequestBody CriteriaUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(criteriaService.update(criteriaId, dto)));
    }

    @DeleteMapping("/{criteriaId}")
    @PreAuthorize("hasAuthority('CRITERIA_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long criteriaId) {
        criteriaService.delete(criteriaId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
