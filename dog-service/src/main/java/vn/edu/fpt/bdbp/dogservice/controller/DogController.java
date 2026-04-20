package vn.edu.fpt.bdbp.dogservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.DogService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;

import java.util.List;

/**
 * API quản lý chó: CRUD, cập nhật trạng thái.
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs")
public class DogController {
    private final DogService dogService;

    public DogController(DogService dogService) {
        this.dogService = dogService;
    }

    /** Lấy danh sách tất cả chó. */
    @GetMapping
    @PreAuthorize("hasAuthority('DOG_VIEW')")
    public ResponseEntity<ApiResponse<PagedResponseDto<DogResponseDto>>> getAllDogs(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String dogCode,
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Long statusId,
            @RequestParam(required = false) String dogStatus,
            @RequestParam(required = false) Long breedId,
            @RequestParam(required = false) String unitCode,
            @RequestParam(required = false) Boolean death,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(
                ApiResponse.success(PaginationUtil.paginate(
                        dogService.searchDogs(keyword, dogCode, q, statusId, dogStatus, breedId, unitCode, death),
                        page, size))
        );
    }

    /**
     * Danh sách chó theo một trạng thái (path: id số, mã enum như BREEDING, hoặc nhãn tiếng Việt);
     * tìm kiếm động và phân trang giống {@link #getAllDogs}.
     */
    @GetMapping("/by-status/{dogStatus}")
    @PreAuthorize("hasAuthority('DOG_VIEW')")
    public ResponseEntity<ApiResponse<PagedResponseDto<DogResponseDto>>> getDogsByDogStatus(
            @PathVariable String dogStatus,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String dogCode,
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Long breedId,
            @RequestParam(required = false) String unitCode,
            @RequestParam(required = false) Boolean death,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(
                ApiResponse.success(PaginationUtil.paginate(
                        dogService.searchDogs(keyword, dogCode, q, null, dogStatus, breedId, unitCode, death),
                        page, size))
        );
    }

    /** Lấy toàn bộ chó (không phân trang). */
    @GetMapping("/all")
    @PreAuthorize("hasAuthority('DOG_VIEW')")
    public ResponseEntity<ApiResponse<List<DogResponseDto>>> getAllDogsWithoutPaging(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String dogCode,
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Long statusId,
            @RequestParam(required = false) String dogStatus,
            @RequestParam(required = false) Long breedId,
            @RequestParam(required = false) String unitCode,
            @RequestParam(required = false) Boolean death) {
        return ResponseEntity.ok(ApiResponse.success(
                dogService.searchDogs(keyword, dogCode, q, statusId, dogStatus, breedId, unitCode, death)));
    }

    /** Lấy chi tiết một chó theo dogCode. */
    @GetMapping("/{dogCode}")
    @PreAuthorize("hasAuthority('DOG_VIEW')")
    public ResponseEntity<ApiResponse<DogResponseDto>> getDogByDogCode(@PathVariable String dogCode) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.getByDogCode(dogCode))
        );
    }

    /** Tạo chó mới (có thể gán cặp đôi qua coupleId trong body). */
    @PostMapping
    @PreAuthorize("hasAuthority('DOG_CREATE')")
    public ResponseEntity<ApiResponse<DogResponseDto>> createDog(
            @Valid @RequestBody DogCreateDto dto
    ) {
        DogResponseDto dog = dogService.createDog(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(dog));
    }

    /** Cập nhật thông tin chó theo dogCode. */
    @PutMapping("/{dogCode}")
    @PreAuthorize("hasAuthority('DOG_UPDATE')")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateDog(
            @PathVariable String dogCode,
            @Validated @RequestBody DogUpdateDto dto
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.updateDog(dogCode, dto))
        );
    }

    /** Cập nhật trạng thái chó theo dogCode (dog_status_id trong bảng 24dp_dms_dog_status). */
    @PatchMapping("/{dogCode}/status")
    @PreAuthorize("hasAuthority('DOG_UPDATE')")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateDogStatus(
            @PathVariable String dogCode,
            @RequestBody DogUpdateDto dto
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.updateDogStatus(dogCode, dto))
        );
    }

    /** Gán/đổi/bỏ cặp đôi cho một chó. */
    @PatchMapping("/{dogCode}/couple")
    @PreAuthorize("hasAuthority('DOG_UPDATE')")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateDogCouple(
            @PathVariable String dogCode,
            @RequestParam(required = false) Long coupleId) {
        return ResponseEntity.ok(ApiResponse.success(dogService.updateDogCouple(dogCode, coupleId)));
    }

}
