package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.util.DateUtil;
import vn.edu.fpt.bdbp.dogservice.dto.*;
import vn.edu.fpt.bdbp.dogservice.service.FeedingPlanService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingStageCode;

@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs/feeding")
public class FeedingPlanController {
    private final FeedingPlanService feedingPlanService;

    public FeedingPlanController(FeedingPlanService feedingPlanService) {
        this.feedingPlanService = feedingPlanService;
    }

    @GetMapping("/plans")
    @PreAuthorize("hasAuthority('FEEDING_VIEW')")
    public ResponseEntity<ApiResponse<PagedResponseDto<FeedingPlanResponseDto>>> listPlans(
            @RequestParam(required = false) FeedingStageCode stage,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(feedingPlanService.listPlans(stage), page, size)));
    }

    @PostMapping("/plans")
    @PreAuthorize("hasAuthority('FEEDING_CREATE')")
    public ResponseEntity<ApiResponse<FeedingPlanResponseDto>> createPlan(@Valid @RequestBody FeedingPlanCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(feedingPlanService.createPlan(dto)));
    }

    @PutMapping("/plans/{planId}")
    @PreAuthorize("hasAuthority('FEEDING_UPDATE')")
    public ResponseEntity<ApiResponse<FeedingPlanResponseDto>> updatePlan(
            @PathVariable Long planId,
            @Valid @RequestBody FeedingPlanUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(feedingPlanService.updatePlan(planId, dto)));
    }

    @PatchMapping("/plans/{planId}/activate")
    @PreAuthorize("hasAuthority('FEEDING_UPDATE')")
    public ResponseEntity<ApiResponse<FeedingPlanResponseDto>> activatePlan(
            @PathVariable Long planId,
            @Valid @RequestBody FeedingPlanActivateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(feedingPlanService.activatePlan(planId, dto)));
    }

    @GetMapping("/plans/{planId}")
    @PreAuthorize("hasAuthority('FEEDING_VIEW')")
    public ResponseEntity<ApiResponse<FeedingPlanDetailResponseDto>> getPlanDetail(@PathVariable Long planId) {
        return ResponseEntity.ok(ApiResponse.success(feedingPlanService.getPlanDetail(planId)));
    }

    @PostMapping("/plans/{planId}/meals")
    @PreAuthorize("hasAuthority('FEEDING_CREATE')")
    public ResponseEntity<ApiResponse<FeedingMealResponseDto>> createMeal(
            @PathVariable Long planId,
            @Valid @RequestBody FeedingMealCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(feedingPlanService.createMeal(planId, dto)));
    }

    @PutMapping("/meals/{mealId}")
    @PreAuthorize("hasAuthority('FEEDING_UPDATE')")
    public ResponseEntity<ApiResponse<FeedingMealResponseDto>> updateMeal(
            @PathVariable Long mealId,
            @Valid @RequestBody FeedingMealUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(feedingPlanService.updateMeal(mealId, dto)));
    }

    @DeleteMapping("/meals/{mealId}")
    @PreAuthorize("hasAuthority('FEEDING_DELETE')")
    public ResponseEntity<ApiResponse<Void>> deleteMeal(@PathVariable Long mealId) {
        feedingPlanService.deleteMeal(mealId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @PostMapping("/meals/{mealId}/items")
    @PreAuthorize("hasAuthority('FEEDING_CREATE')")
    public ResponseEntity<ApiResponse<FeedingMealItemResponseDto>> createItem(
            @PathVariable Long mealId,
            @Valid @RequestBody FeedingMealItemCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(feedingPlanService.createMealItem(mealId, dto)));
    }

    @PutMapping("/items/{itemId}")
    @PreAuthorize("hasAuthority('FEEDING_UPDATE')")
    public ResponseEntity<ApiResponse<FeedingMealItemResponseDto>> updateItem(
            @PathVariable Long itemId,
            @Valid @RequestBody FeedingMealItemUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(feedingPlanService.updateMealItem(itemId, dto)));
    }

    @DeleteMapping("/items/{itemId}")
    @PreAuthorize("hasAuthority('FEEDING_DELETE')")
    public ResponseEntity<ApiResponse<Void>> deleteItem(@PathVariable Long itemId) {
        feedingPlanService.deleteMealItem(itemId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @PostMapping("/assignments")
    @PreAuthorize("hasAuthority('FEEDING_CREATE')")
    public ResponseEntity<ApiResponse<FeedingPlanAssignmentResponseDto>> createAssignment(
            @Valid @RequestBody FeedingPlanAssignmentCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(feedingPlanService.createAssignment(dto)));
    }

    @GetMapping("/{dogCode}/current-plan")
    @PreAuthorize("hasAuthority('FEEDING_VIEW')")
    public ResponseEntity<ApiResponse<DogCurrentFeedingPlanResponseDto>> getCurrentPlanForDog(
            @PathVariable String dogCode) {
        return ResponseEntity.ok(ApiResponse.success(feedingPlanService.getCurrentPlanForDog(dogCode, DateUtil.now())));
    }

    /** Thống kê: tổng chó sống, theo trạng thái; khẩu phần & trần chi phí/ngày (theo kế hoạch đang áp dụng). */
    @GetMapping("/statistics")
    @PreAuthorize("hasAuthority('FEEDING_VIEW')")
    public ResponseEntity<ApiResponse<DogFeedingStatisticsResponseDto>> feedingStatistics() {
        return ResponseEntity.ok(ApiResponse.success(feedingPlanService.getFeedingStatistics()));
    }
}
