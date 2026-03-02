package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.CoupleService;

@RestController
@RequestMapping("/dogs/couples")
@RequiredArgsConstructor
public class CoupleController {
    private final CoupleService coupleService;

    @PostMapping
    public ResponseEntity<ApiResponse<CoupleResponseDto>> createCouple(
            @Valid @RequestBody CoupleCreateDto dto) {
        CoupleResponseDto created = coupleService.createCouple(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CoupleResponseDto>> getCouple(@PathVariable Long id) {
        CoupleResponseDto couple = coupleService.getByCoupleId(id);
        return ResponseEntity.ok(ApiResponse.success(couple));
    }
}
