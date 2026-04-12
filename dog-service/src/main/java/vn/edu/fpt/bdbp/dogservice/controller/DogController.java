package vn.edu.fpt.bdbp.dogservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingReadinessUpdateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCurrentFeedingPlanResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.DogService;
import vn.edu.fpt.bdbp.dogservice.service.FeedingPlanService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;
import vn.edu.fpt.bdbp.common.util.DateUtil;

import java.util.List;

/**
 * API quản lý chó: CRUD, cập nhật trạng thái.
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs")
public class DogController {
    private final DogService dogService;
    private final FeedingPlanService feedingPlanService;

    public DogController(DogService dogService, FeedingPlanService feedingPlanService) {
        this.dogService = dogService;
        this.feedingPlanService = feedingPlanService;
    }

    /** Lấy danh sách tất cả chó. */
    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponseDto<DogResponseDto>>> getAllDogs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(
                ApiResponse.success(PaginationUtil.paginate(dogService.getAllDog(), page, size))
        );
    }

    /**
     * Chó cái chó giống sẵn sàng phối (khi đã chọn chó đực chó giống {@code maleDogCode}).
     */
    @GetMapping("/breeding/females-ready")
    public ResponseEntity<ApiResponse<PagedResponseDto<DogResponseDto>>> listFemaleBreedingReady(
            @RequestParam String maleDogCode,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(dogService.listFemaleBreedingReadyForMale(maleDogCode), page, size)));
    }

    /** Danh sách option sẵn sàng phối (tiếng Việt). */
    @GetMapping("/breeding-readiness/options")
    public ResponseEntity<ApiResponse<PagedResponseDto<String>>> getBreedingReadinessOptions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(dogService.getBreedingReadinessOptions(), page, size)));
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

    /** Cập nhật trạng thái chó theo dogCode (dog_status_id trong bảng 24dp_dms_dog_status). */
    @PatchMapping("/{dogCode}/status")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateDogStatus(
            @PathVariable String dogCode,
            @RequestParam Long statusId
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.updateDogStatus(dogCode, statusId))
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

    /** Cập nhật sẵn sàng phối (chó cái chó giống): Sẵn sàng phối / Chưa sẵn sàng phối. */
    @PatchMapping("/{dogCode}/breeding-readiness")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateBreedingReadiness(
            @PathVariable String dogCode,
            @Validated @RequestBody BreedingReadinessUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(dogService.updateBreedingReadiness(dogCode, dto)));
    }

    /** Lấy kế hoạch ăn hiện hành: ưu tiên DOG (cá biệt), sau DOG_STATUS (theo trạng thái), sau đó theo giai đoạn (stage). */
    @GetMapping("/{dogCode}/feeding/current-plan")
    public ResponseEntity<ApiResponse<DogCurrentFeedingPlanResponseDto>> getCurrentFeedingPlan(@PathVariable String dogCode) {
        return ResponseEntity.ok(ApiResponse.success(feedingPlanService.getCurrentPlanForDog(dogCode, DateUtil.now())));
    }
}
