package vn.edu.fpt.bdbp.dogservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogHistoryResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.service.DogService;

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

    /** Lấy chi tiết một chó theo id. */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DogResponseDto>> getDogById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.getByDogId(id))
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

    /** Cập nhật thông tin chó theo id. */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateDog(
            @PathVariable Long id,
            @Validated @RequestBody DogUpdateDto dto
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.updateDog(id, dto))
        );
    }

    /** Cập nhật trạng thái chó theo id */
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateDogStatus(
            @PathVariable Long id,
            @RequestParam Long statusId
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.updateDogStatus(id, statusId))
        );
    }

    /** Gán cặp đôi cho chó */
    @PatchMapping("/{id}/couple")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateDogCouple(
            @PathVariable Long id,
            @RequestParam(required = false) Long coupleId
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.updateDogCouple(id, coupleId))
        );
    }
}
