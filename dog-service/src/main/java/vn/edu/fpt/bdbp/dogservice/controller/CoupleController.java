package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleDogsResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleStatusUpdateDto;
import vn.edu.fpt.bdbp.dogservice.service.CoupleService;

import java.util.List;

/**
 * API quản lý cặp đôi (ghép đôi) và danh sách chó con theo cặp.
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs/couples")
@RequiredArgsConstructor
public class CoupleController {
    private final CoupleService coupleService;

    /** Tạo cặp đôi mới (bố, mẹ, ngày phối). */
    @PostMapping
    public ResponseEntity<ApiResponse<CoupleResponseDto>> createCouple(
            @Valid @RequestBody CoupleCreateDto dto) {
        CoupleResponseDto created = coupleService.createCouple(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(created));
    }

    /** Lấy chi tiết một cặp đôi theo id. */
    @GetMapping("/{coupleId}")
    public ResponseEntity<ApiResponse<CoupleResponseDto>> getCouple(@PathVariable Long coupleId) {
        CoupleResponseDto couple = coupleService.getByCoupleId(coupleId);
        return ResponseEntity.ok(ApiResponse.success(couple));
    }

    /** Lấy danh sách tất cả cặp đôi. */
    @GetMapping
    public ResponseEntity<ApiResponse<List<CoupleResponseDto>>> getAllCouples() {
        return ResponseEntity.ok(ApiResponse.success(coupleService.getAllCouples()));
    }

    /** Danh sách chó con thuộc cặp đôi (id là coupleId).  */
    @GetMapping("/{coupleId}/children")
    public ResponseEntity<ApiResponse<CoupleDogsResponseDto>> getDogsByCoupleId(@PathVariable Long coupleId) {
        CoupleDogsResponseDto result = coupleService.getDogsByCoupleId(coupleId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /** Cập nhật trạng thái cặp đôi theo workflow. */
    @PatchMapping("/{coupleId}/status")
    public ResponseEntity<ApiResponse<CoupleResponseDto>> updateCoupleStatus(
            @PathVariable Long coupleId,
            @Valid @RequestBody CoupleStatusUpdateDto dto) {
        CoupleResponseDto updated = coupleService.updateCoupleStatus(coupleId, dto.getStatus());
        return ResponseEntity.ok(ApiResponse.success(updated));
    }
}
