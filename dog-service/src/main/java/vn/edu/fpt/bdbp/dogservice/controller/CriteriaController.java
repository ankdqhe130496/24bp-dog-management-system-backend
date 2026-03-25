package vn.edu.fpt.bdbp.dogservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.CriteriaService;

import java.util.List;

/**
 * API danh mục tiêu chí đánh giá (Criteria).
 */
@RestController
@RequestMapping(CommonConstants.API_PREFIX +  "/dogs/criteria")
@RequiredArgsConstructor
public class CriteriaController {

    private final CriteriaService criteriaService;

    /** Lấy tất cả tiêu chí. */
    @GetMapping
    public ResponseEntity<ApiResponse<List<CriteriaResponseDto>>> getAllCriteria() {
        return ResponseEntity.ok(ApiResponse.success(criteriaService.getAllCriteria()));
    }

    /** Lấy chi tiết một tiêu chí theo id. */
    @GetMapping("/{criteriaId}")
    public ResponseEntity<ApiResponse<CriteriaResponseDto>> getCriteriaById(@PathVariable Long criteriaId) {
        return ResponseEntity.ok(ApiResponse.success(criteriaService.getByCriteriaId(criteriaId)));
    }
}
