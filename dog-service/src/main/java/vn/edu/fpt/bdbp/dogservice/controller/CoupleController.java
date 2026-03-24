package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleDogsResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.CoupleService;

import java.util.List;

/**
 * API quản lý cặp đôi (ghép đôi) và danh sách chó con theo cặp.
 */
@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/dogs/couples")
@RequiredArgsConstructor
public class CoupleController {
    private final CoupleService coupleService;

    /** Tạo cặp đôi mới (bố, mẹ, ngày phối, trạng thái). */
    @PostMapping
    public ResponseEntity<ApiResponse<CoupleResponseDto>> createCouple(
            @Valid @RequestBody CoupleCreateDto dto) {
        CoupleResponseDto created = coupleService.createCouple(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(created));
    }

    /** Lấy chi tiết một cặp đôi theo id. */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CoupleResponseDto>> getCouple(@PathVariable Long id) {
        CoupleResponseDto couple = coupleService.getByCoupleId(id);
        return ResponseEntity.ok(ApiResponse.success(couple));
    }

    /** Lấy danh sách tất cả cặp đôi. */
    @GetMapping
    public ResponseEntity<ApiResponse<List<CoupleResponseDto>>> getAllCouples() {
        return ResponseEntity.ok(ApiResponse.success(coupleService.getAllCouples()));
    }

    /** Danh sách chó con thuộc cặp đôi (id là coupleId).  */
    @GetMapping("/{id}/children")
    public ResponseEntity<ApiResponse<CoupleDogsResponseDto>> getDogsByCoupleId(@PathVariable Long id) {
        CoupleDogsResponseDto result = coupleService.getDogsByCoupleId(id);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}
