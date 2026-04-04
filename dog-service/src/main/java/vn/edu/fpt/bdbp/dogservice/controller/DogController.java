package vn.edu.fpt.bdbp.dogservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.service.DogService;
import vn.edu.fpt.bdbp.dogservice.util.DogStatus;

import java.util.List;

/**
 * API quản lý chó: CRUD, cập nhật trạng thái.
 */
@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/dogs")
public class DogController {
    private final DogService dogService;

    public DogController(DogService dogService) {
        this.dogService = dogService;
    }

    /** Lấy danh sách tất cả chó. */
    @GetMapping
    public ResponseEntity<ApiResponse<List<DogResponseDto>>> getAllDogs() {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.getAllDog())
        );
    }

    /** Lấy chi tiết một chó theo dogCode. */
    @GetMapping("/{dogCode}")
    public ResponseEntity<ApiResponse<DogResponseDto>> getDogByDogCode(@PathVariable String dogCode) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.getByDogCode(dogCode))
        );
    }

    /** Tạo chó mới (có thể gán cặp đôi qua coupleId trong body). */
    @PostMapping
    public ResponseEntity<ApiResponse<DogResponseDto>> createDog(
            @Validated @RequestBody DogCreateDto dto
    ) {
        DogResponseDto dog = dogService.createDog(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(dog));
    }

    /** Cập nhật thông tin chó theo dogCode. */
    @PutMapping("/{dogCode}")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateDog(
            @PathVariable String dogCode,
            @Validated @RequestBody DogUpdateDto dto
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.updateDog(dogCode, dto))
        );
    }

    /** Cập nhật trạng thái chó theo dogCode (truyền label tiếng Việt, số 0–6 hoặc tên enum PUPPY, …). */
    @PatchMapping("/{dogCode}/status")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateDogStatus(
            @PathVariable String dogCode,
            @RequestParam String dogStatus
    ) {
        DogStatus status = DogStatus.fromLabel(dogStatus);
        return ResponseEntity.ok(
                ApiResponse.success(dogService.updateDogStatus(dogCode, status))
        );
    }

    /** Gán cặp đôi cho chó */
    @PatchMapping("/{dogCode}/couple")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateDogCouple(
            @PathVariable String dogCode,
            @RequestParam(required = false) Long coupleId
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.updateDogCouple(dogCode, coupleId))
        );
    }
}
