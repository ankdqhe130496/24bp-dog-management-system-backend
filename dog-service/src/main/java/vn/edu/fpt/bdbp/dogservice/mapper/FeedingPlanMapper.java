package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.*;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingMeal;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingMealItem;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingPlan;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingPlanAssignment;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingCostMode;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class FeedingPlanMapper {

    public FeedingPlanResponseDto toPlanResponse(FeedingPlan entity) {
        if (entity == null) {
            return null;
        }
        return new FeedingPlanResponseDto(
                entity.getId(),
                entity.getStageCode(),
                entity.getStageCode() != null ? entity.getStageCode().getLabel() : null,
                entity.getPlanName(),
                entity.getDailyKcalTarget(),
                entity.getDailyCostCap(),
                entity.getCostMode(),
                entity.getDecisionNo(),
                entity.getDecisionNote(),
                entity.getEffectiveFrom(),
                entity.getEffectiveTo(),
                entity.isActive()
        );
    }

    public FeedingPlan toEntity(FeedingPlanCreateDto dto) {
        FeedingPlan entity = new FeedingPlan();
        entity.setStageCode(dto.getStageCode());
        entity.setPlanName(dto.getPlanName());
        entity.setDailyKcalTarget(dto.getDailyKcalTarget());
        entity.setDailyCostCap(dto.getDailyCostCap());
        entity.setCostMode(FeedingCostMode.MANUAL);
        entity.setDecisionNo(dto.getDecisionNo());
        entity.setDecisionNote(dto.getDecisionNote());
        entity.setEffectiveFrom(dto.getEffectiveFrom());
        entity.setEffectiveTo(dto.getEffectiveTo());
        entity.setActive(false);
        return entity;
    }

    public void applyPlanUpdate(FeedingPlan entity, FeedingPlanUpdateDto dto) {
        entity.setStageCode(dto.getStageCode());
        entity.setPlanName(dto.getPlanName());
        entity.setDailyKcalTarget(dto.getDailyKcalTarget());
        entity.setDailyCostCap(dto.getDailyCostCap());
        entity.setDecisionNo(dto.getDecisionNo());
        entity.setDecisionNote(dto.getDecisionNote());
        entity.setEffectiveFrom(dto.getEffectiveFrom());
        entity.setEffectiveTo(dto.getEffectiveTo());
    }

    public FeedingMealResponseDto toMealResponse(FeedingMeal meal, List<FeedingMealItemResponseDto> items) {
        return new FeedingMealResponseDto(
                meal.getId(),
                meal.getMealName(),
                meal.getMealTime(),
                meal.getDisplayOrder(),
                items
        );
    }

    public FeedingMealItemResponseDto toMealItemResponse(FeedingMealItem item) {
        return new FeedingMealItemResponseDto(
                item.getId(),
                item.getItemName(),
                item.getWeightG(),
                item.getProteinG(),
                item.getFatG(),
                item.getCarbG(),
                item.getFiberG(),
                item.getNote()
        );
    }

    public FeedingPlanAssignmentResponseDto toAssignmentResponse(FeedingPlanAssignment entity) {
        return new FeedingPlanAssignmentResponseDto(
                entity.getId(),
                entity.getScopeType(),
                entity.getDogStatus() != null ? entity.getDogStatus().getId() : null,
                entity.getDogStatus() != null ? entity.getDogStatus().getStatusName() : null,
                entity.getDogCode(),
                entity.getFeedingPlan() != null ? entity.getFeedingPlan().getId() : null,
                entity.getFeedingPlan() != null ? entity.getFeedingPlan().getPlanName() : null,
                entity.getEffectiveFrom(),
                entity.getEffectiveTo(),
                entity.isActive()
        );
    }

    public FeedingMacroSummaryDto summarize(List<FeedingMealItem> items) {
        BigDecimal totalWeight = BigDecimal.ZERO;
        BigDecimal totalProtein = BigDecimal.ZERO;
        BigDecimal totalFat = BigDecimal.ZERO;
        BigDecimal totalCarb = BigDecimal.ZERO;
        BigDecimal totalFiber = BigDecimal.ZERO;
        for (FeedingMealItem item : items) {
            totalWeight = totalWeight.add(nvl(item.getWeightG()));
            totalProtein = totalProtein.add(nvl(item.getProteinG()));
            totalFat = totalFat.add(nvl(item.getFatG()));
            totalCarb = totalCarb.add(nvl(item.getCarbG()));
            totalFiber = totalFiber.add(nvl(item.getFiberG()));
        }
        return new FeedingMacroSummaryDto(totalWeight, totalProtein, totalFat, totalCarb, totalFiber);
    }

    public List<FeedingMealItemResponseDto> toMealItemResponses(List<FeedingMealItem> items) {
        List<FeedingMealItemResponseDto> responses = new ArrayList<>();
        for (FeedingMealItem item : items) {
            responses.add(toMealItemResponse(item));
        }
        return responses;
    }

    private static BigDecimal nvl(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }
}
