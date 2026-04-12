package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.*;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingPlan;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingStageCode;

import java.time.LocalDateTime;
import java.util.List;

public interface FeedingPlanService {
    List<FeedingPlanResponseDto> listPlans(FeedingStageCode stageCode);

    FeedingPlanResponseDto createPlan(FeedingPlanCreateDto dto);

    FeedingPlanResponseDto updatePlan(Long planId, FeedingPlanUpdateDto dto);

    FeedingPlanResponseDto activatePlan(Long planId, FeedingPlanActivateDto dto);

    FeedingPlanDetailResponseDto getPlanDetail(Long planId);

    FeedingMealResponseDto createMeal(Long planId, FeedingMealCreateDto dto);

    FeedingMealResponseDto updateMeal(Long mealId, FeedingMealUpdateDto dto);

    void deleteMeal(Long mealId);

    FeedingMealItemResponseDto createMealItem(Long mealId, FeedingMealItemCreateDto dto);

    FeedingMealItemResponseDto updateMealItem(Long itemId, FeedingMealItemUpdateDto dto);

    void deleteMealItem(Long itemId);

    FeedingPlanAssignmentResponseDto createAssignment(FeedingPlanAssignmentCreateDto dto);

    DogCurrentFeedingPlanResponseDto getCurrentPlanForDog(String dogCode, LocalDateTime atTime);

    FeedingPlan resolveCurrentPlanForDog(String dogCode, LocalDateTime atTime);

    /** Thống kê chó, khẩu phần và chi phí dự kiến/ngày theo trạng thái (chỉ chó còn sống). */
    DogFeedingStatisticsResponseDto getFeedingStatistics();
}
