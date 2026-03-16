package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.DogWeightCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogWeightResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.DogWeightService;

import java.util.List;

/**
 * API cân nặng chó: thêm lần cân, xem lịch sử cân theo dogCode (thống nhất với Photo).
 */
@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/dogs/{dogCode}/weights")
@RequiredArgsConstructor
public class DogWeightController {
    private final DogWeightService dogWeightService;

    /** Thêm một lần cân cho chó. */
    @PostMapping
    public ResponseEntity<ApiResponse<DogWeightResponseDto>> addWeight(
            @PathVariable String dogCode,
            @Valid @RequestBody DogWeightCreateDto dto) {
        DogWeightResponseDto created = dogWeightService.addWeight(dogCode, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }

    /** Lấy danh sách cân nặng của chó theo dogCode (mới nhất trước). */
    @GetMapping
    public ResponseEntity<ApiResponse<List<DogWeightResponseDto>>> getWeightsByDogCode(@PathVariable String dogCode) {
        return ResponseEntity.ok(ApiResponse.success(dogWeightService.getWeightsByDogCode(dogCode)));
    }
}
