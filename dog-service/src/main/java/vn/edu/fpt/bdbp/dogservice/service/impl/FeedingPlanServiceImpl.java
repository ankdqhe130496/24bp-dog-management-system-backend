package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.common.util.DateUtil;
import vn.edu.fpt.bdbp.dogservice.dto.*;
import vn.edu.fpt.bdbp.dogservice.entity.*;
import vn.edu.fpt.bdbp.dogservice.mapper.FeedingPlanMapper;
import vn.edu.fpt.bdbp.dogservice.repository.*;
import vn.edu.fpt.bdbp.dogservice.service.FeedingPlanService;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogStatusCode;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingAssignmentScopeType;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingStageCode;
import vn.edu.fpt.bdbp.dogservice.util.validator.DogStatusTransitionValidator;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FeedingPlanServiceImpl implements FeedingPlanService {
    private final FeedingPlanRepository feedingPlanRepository;
    private final FeedingMealRepository feedingMealRepository;
    private final FeedingMealItemRepository feedingMealItemRepository;
    private final FeedingPlanAssignmentRepository assignmentRepository;
    private final DogRepository dogRepository;
    private final DogStatusRepository dogStatusRepository;
    private final FeedingPlanMapper feedingPlanMapper;

    public FeedingPlanServiceImpl(FeedingPlanRepository feedingPlanRepository,
                                  FeedingMealRepository feedingMealRepository,
                                  FeedingMealItemRepository feedingMealItemRepository,
                                  FeedingPlanAssignmentRepository assignmentRepository,
                                  DogRepository dogRepository,
                                  DogStatusRepository dogStatusRepository,
                                  FeedingPlanMapper feedingPlanMapper) {
        this.feedingPlanRepository = feedingPlanRepository;
        this.feedingMealRepository = feedingMealRepository;
        this.feedingMealItemRepository = feedingMealItemRepository;
        this.assignmentRepository = assignmentRepository;
        this.dogRepository = dogRepository;
        this.dogStatusRepository = dogStatusRepository;
        this.feedingPlanMapper = feedingPlanMapper;
    }

    @Override
    public List<FeedingPlanResponseDto> listPlans(FeedingStageCode stageCode) {
        List<FeedingPlan> plans = stageCode == null
                ? feedingPlanRepository.findAll()
                : feedingPlanRepository.findByStageCodeOrderByIdDesc(stageCode);
        List<FeedingPlanResponseDto> responses = new ArrayList<>();
        for (FeedingPlan plan : plans) {
            responses.add(feedingPlanMapper.toPlanResponse(plan));
        }
        return responses;
    }

    @Override
    public FeedingPlanResponseDto createPlan(FeedingPlanCreateDto dto) {
        validateEffectiveRange(dto.getEffectiveFrom(), dto.getEffectiveTo());
        FeedingPlan entity = feedingPlanMapper.toEntity(dto);
        applyAuditOnCreate(entity);
        return feedingPlanMapper.toPlanResponse(feedingPlanRepository.save(entity));
    }

    @Override
    public FeedingPlanResponseDto updatePlan(Long planId, FeedingPlanUpdateDto dto) {
        validateEffectiveRange(dto.getEffectiveFrom(), dto.getEffectiveTo());
        FeedingPlan plan = findPlan(planId);
        if (plan.isActive()) {
            throw new BadRequestException("Kế hoạch đang hiệu lực, không được sửa trực tiếp. Hãy tạo phiên bản mới.");
        }
        feedingPlanMapper.applyPlanUpdate(plan, dto);
        applyAuditOnUpdate(plan);
        return feedingPlanMapper.toPlanResponse(feedingPlanRepository.save(plan));
    }

    @Override
    public FeedingPlanResponseDto activatePlan(Long planId, FeedingPlanActivateDto dto) {
        validateEffectiveRange(dto.getEffectiveFrom(), dto.getEffectiveTo());
        FeedingPlan plan = findPlan(planId);
        plan.setEffectiveFrom(dto.getEffectiveFrom());
        plan.setEffectiveTo(dto.getEffectiveTo());
        plan.setActive(true);
        closeOtherActivePlans(plan);
        applyAuditOnUpdate(plan);
        return feedingPlanMapper.toPlanResponse(feedingPlanRepository.save(plan));
    }

    @Override
    public FeedingPlanDetailResponseDto getPlanDetail(Long planId) {
        FeedingPlan plan = findPlan(planId);
        List<FeedingMeal> meals = feedingMealRepository.findByFeedingPlan_IdOrderByDisplayOrderAsc(planId);
        List<FeedingMealResponseDto> mealResponses = new ArrayList<>();
        List<FeedingMealItem> allItems = new ArrayList<>();
        for (FeedingMeal meal : meals) {
            List<FeedingMealItem> items = feedingMealItemRepository.findByFeedingMeal_IdOrderByIdAsc(meal.getId());
            allItems.addAll(items);
            mealResponses.add(feedingPlanMapper.toMealResponse(meal, feedingPlanMapper.toMealItemResponses(items)));
        }
        return new FeedingPlanDetailResponseDto(
                feedingPlanMapper.toPlanResponse(plan),
                mealResponses,
                feedingPlanMapper.summarize(allItems)
        );
    }

    @Override
    public FeedingMealResponseDto createMeal(Long planId, FeedingMealCreateDto dto) {
        FeedingPlan plan = findPlan(planId);
        ensurePlanEditable(plan);
        validateMealTimeUnique(planId, null, dto.getMealTime());
        FeedingMeal meal = new FeedingMeal();
        meal.setFeedingPlan(plan);
        meal.setMealName(dto.getMealName());
        meal.setMealTime(dto.getMealTime());
        meal.setDisplayOrder(dto.getDisplayOrder());
        FeedingMeal saved = feedingMealRepository.save(meal);
        return feedingPlanMapper.toMealResponse(saved, List.of());
    }

    @Override
    public FeedingMealResponseDto updateMeal(Long mealId, FeedingMealUpdateDto dto) {
        FeedingMeal meal = findMeal(mealId);
        ensurePlanEditable(meal.getFeedingPlan());
        validateMealTimeUnique(meal.getFeedingPlan().getId(), mealId, dto.getMealTime());
        meal.setMealName(dto.getMealName());
        meal.setMealTime(dto.getMealTime());
        meal.setDisplayOrder(dto.getDisplayOrder());
        FeedingMeal saved = feedingMealRepository.save(meal);
        List<FeedingMealItem> items = feedingMealItemRepository.findByFeedingMeal_IdOrderByIdAsc(saved.getId());
        return feedingPlanMapper.toMealResponse(saved, feedingPlanMapper.toMealItemResponses(items));
    }

    @Override
    public void deleteMeal(Long mealId) {
        FeedingMeal meal = findMeal(mealId);
        ensurePlanEditable(meal.getFeedingPlan());
        List<FeedingMealItem> items = feedingMealItemRepository.findByFeedingMeal_IdOrderByIdAsc(mealId);
        feedingMealItemRepository.deleteAll(items);
        feedingMealRepository.delete(meal);
    }

    @Override
    public FeedingMealItemResponseDto createMealItem(Long mealId, FeedingMealItemCreateDto dto) {
        FeedingMeal meal = findMeal(mealId);
        ensurePlanEditable(meal.getFeedingPlan());
        validateNutritionValues(dto.getWeightG(), dto.getProteinG(), dto.getFatG(), dto.getCarbG(), dto.getFiberG());
        FeedingMealItem item = new FeedingMealItem();
        item.setFeedingMeal(meal);
        item.setItemName(dto.getItemName());
        item.setWeightG(dto.getWeightG());
        item.setProteinG(dto.getProteinG());
        item.setFatG(dto.getFatG());
        item.setCarbG(dto.getCarbG());
        item.setFiberG(dto.getFiberG());
        item.setNote(dto.getNote());
        return feedingPlanMapper.toMealItemResponse(feedingMealItemRepository.save(item));
    }

    @Override
    public FeedingMealItemResponseDto updateMealItem(Long itemId, FeedingMealItemUpdateDto dto) {
        FeedingMealItem item = findMealItem(itemId);
        ensurePlanEditable(item.getFeedingMeal().getFeedingPlan());
        validateNutritionValues(dto.getWeightG(), dto.getProteinG(), dto.getFatG(), dto.getCarbG(), dto.getFiberG());
        item.setItemName(dto.getItemName());
        item.setWeightG(dto.getWeightG());
        item.setProteinG(dto.getProteinG());
        item.setFatG(dto.getFatG());
        item.setCarbG(dto.getCarbG());
        item.setFiberG(dto.getFiberG());
        item.setNote(dto.getNote());
        return feedingPlanMapper.toMealItemResponse(feedingMealItemRepository.save(item));
    }

    @Override
    public void deleteMealItem(Long itemId) {
        FeedingMealItem item = findMealItem(itemId);
        ensurePlanEditable(item.getFeedingMeal().getFeedingPlan());
        feedingMealItemRepository.delete(item);
    }

    @Override
    public FeedingPlanAssignmentResponseDto createAssignment(FeedingPlanAssignmentCreateDto dto) {
        validateEffectiveRange(dto.getEffectiveFrom(), dto.getEffectiveTo());
        FeedingPlan plan = findPlan(dto.getFeedingPlanId());
        if (!plan.isActive()) {
            throw new BadRequestException("Chỉ được gán kế hoạch đã kích hoạt.");
        }
        FeedingPlanAssignment entity = new FeedingPlanAssignment();
        entity.setScopeType(dto.getScopeType());
        entity.setFeedingPlan(plan);
        entity.setEffectiveFrom(dto.getEffectiveFrom());
        entity.setEffectiveTo(dto.getEffectiveTo());
        entity.setActive(true);
        if (dto.getScopeType() == FeedingAssignmentScopeType.DOG) {
            if (dto.getDogCode() == null || dto.getDogCode().isBlank()) {
                throw new BadRequestException("Thiếu mã chó khi gán theo DOG.");
            }
            if (dto.getDogStatusId() != null) {
                throw new BadRequestException("Không gửi dog_status_id khi gán theo DOG.");
            }
            Dog targetDog = dogRepository.findByDogCode(dto.getDogCode().trim());
            if (targetDog == null) {
                throw new BadRequestException("Không tìm thấy chó với mã: " + dto.getDogCode());
            }
            entity.setDogCode(targetDog.getDogCode());
            entity.setDogStatus(null);
            closeOtherDogAssignments(targetDog.getDogCode());
        } else if (dto.getScopeType() == FeedingAssignmentScopeType.DOG_STATUS) {
            if (dto.getDogStatusId() == null) {
                throw new BadRequestException("Thiếu trạng thái chó khi gán theo DOG_STATUS.");
            }
            if (dto.getDogCode() != null && !dto.getDogCode().isBlank()) {
                throw new BadRequestException("Không gửi dog_code khi gán theo DOG_STATUS.");
            }
            DogStatus status = dogStatusRepository.findById(dto.getDogStatusId())
                    .orElseThrow(() -> new BadRequestException("Không tìm thấy trạng thái chó với id: " + dto.getDogStatusId()));
            entity.setDogStatus(status);
            entity.setDogCode(null);
            closeOtherStatusAssignments(status.getId());
        } else {
            throw new BadRequestException("Loại phạm vi gán kế hoạch không hợp lệ.");
        }
        return feedingPlanMapper.toAssignmentResponse(assignmentRepository.save(entity));
    }

    @Override
    public DogCurrentFeedingPlanResponseDto getCurrentPlanForDog(String dogCode, LocalDateTime atTime) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new BadRequestException("Không tìm thấy chó với mã: " + dogCode);
        }
        FeedingPlan plan = resolveCurrentPlanForDog(dogCode, atTime);
        FeedingPlanDetailResponseDto detail = plan == null ? null : getPlanDetail(plan.getId());
        return new DogCurrentFeedingPlanResponseDto(
                dog.getDogCode(),
                dog.getName(),
                dog.getDogStatus() != null ? dog.getDogStatus().getId() : null,
                dog.getDogStatus() != null ? dog.getDogStatus().getStatusName() : null,
                detail
        );
    }

    @Override
    public FeedingPlan resolveCurrentPlanForDog(String dogCode, LocalDateTime atTime) {
        LocalDateTime queryTime = atTime == null ? DateUtil.now() : atTime;
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            return null;
        }
        List<FeedingPlanAssignment> dogAssignments = assignmentRepository.findActiveDogAssignments(
                FeedingAssignmentScopeType.DOG, dogCode, queryTime);
        if (!dogAssignments.isEmpty() && dogAssignments.get(0).getFeedingPlan() != null) {
            return dogAssignments.get(0).getFeedingPlan();
        }

        if (dog.getDogStatus() != null) {
            List<FeedingPlanAssignment> statusAssignments = assignmentRepository.findActiveStatusAssignments(
                    FeedingAssignmentScopeType.DOG_STATUS, dog.getDogStatus().getId(), queryTime);
            if (!statusAssignments.isEmpty() && statusAssignments.get(0).getFeedingPlan() != null) {
                return statusAssignments.get(0).getFeedingPlan();
            }
        }

        FeedingStageCode stageCode = resolveStageCode(dog);
        if (stageCode == null) {
            return null;
        }
        List<FeedingPlan> activePlans = feedingPlanRepository.findActiveByStageAndTime(stageCode, queryTime);
        return activePlans.isEmpty() ? null : activePlans.get(0);
    }

    private FeedingPlan findPlan(Long id) {
        return feedingPlanRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy kế hoạch dinh dưỡng với id: " + id));
    }

    private FeedingMeal findMeal(Long id) {
        return feedingMealRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy bữa ăn với id: " + id));
    }

    private FeedingMealItem findMealItem(Long id) {
        return feedingMealItemRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy món ăn với id: " + id));
    }

    private static void ensurePlanEditable(FeedingPlan plan) {
        if (plan.isActive()) {
            throw new BadRequestException("Kế hoạch đang hiệu lực, không sửa trực tiếp thành phần bữa ăn.");
        }
    }

    private void validateMealTimeUnique(Long planId, Long currentMealId, java.time.LocalTime mealTime) {
        if (mealTime == null) {
            return;
        }
        List<FeedingMeal> meals = feedingMealRepository.findByFeedingPlan_IdOrderByDisplayOrderAsc(planId);
        for (FeedingMeal meal : meals) {
            if (currentMealId != null && meal.getId().equals(currentMealId)) {
                continue;
            }
            if (mealTime.equals(meal.getMealTime())) {
                throw new BadRequestException("Giờ bữa ăn đã tồn tại trong kế hoạch.");
            }
        }
    }

    private static void validateEffectiveRange(LocalDateTime from, LocalDateTime to) {
        if (from == null) {
            throw new BadRequestException("Thiếu thời điểm bắt đầu hiệu lực.");
        }
        if (to != null && !from.isBefore(to)) {
            throw new BadRequestException("Thời điểm bắt đầu phải nhỏ hơn thời điểm kết thúc.");
        }
    }

    private static void validateNutritionValues(BigDecimal weight, BigDecimal protein, BigDecimal fat,
                                                BigDecimal carb, BigDecimal fiber) {
        assertNonNegative(weight, "Khối lượng");
        assertNonNegative(protein, "Protein");
        assertNonNegative(fat, "Chất béo");
        assertNonNegative(carb, "Tinh bột");
        assertNonNegative(fiber, "Chất xơ");
    }

    private static void assertNonNegative(BigDecimal value, String field) {
        if (value != null && value.compareTo(BigDecimal.ZERO) < 0) {
            throw new BadRequestException(field + " không được âm.");
        }
    }

    private void closeOtherActivePlans(FeedingPlan activePlan) {
        List<FeedingPlan> sameStage = feedingPlanRepository.findByStageCodeOrderByIdDesc(activePlan.getStageCode());
        for (FeedingPlan plan : sameStage) {
            if (!plan.getId().equals(activePlan.getId()) && plan.isActive()) {
                plan.setActive(false);
                if (plan.getEffectiveTo() == null || plan.getEffectiveTo().isAfter(activePlan.getEffectiveFrom())) {
                    plan.setEffectiveTo(activePlan.getEffectiveFrom());
                }
                applyAuditOnUpdate(plan);
                feedingPlanRepository.save(plan);
            }
        }
    }

    private void closeOtherStatusAssignments(Long dogStatusId) {
        List<FeedingPlanAssignment> activeAssignments = assignmentRepository.findActiveByStatusId(
                FeedingAssignmentScopeType.DOG_STATUS, dogStatusId);
        for (FeedingPlanAssignment assignment : activeAssignments) {
            assignment.setActive(false);
            if (assignment.getEffectiveTo() == null) {
                assignment.setEffectiveTo(DateUtil.now());
            }
            assignmentRepository.save(assignment);
        }
    }

    private void closeOtherDogAssignments(String dogCode) {
        List<FeedingPlanAssignment> activeAssignments = assignmentRepository.findActiveByDogCode(
                FeedingAssignmentScopeType.DOG, dogCode);
        for (FeedingPlanAssignment assignment : activeAssignments) {
            assignment.setActive(false);
            if (assignment.getEffectiveTo() == null) {
                assignment.setEffectiveTo(DateUtil.now());
            }
            assignmentRepository.save(assignment);
        }
    }

    private static FeedingStageCode resolveStageCode(Dog dog) {
        if (dog.getDogStatus() == null) {
            return null;
        }
        DogStatusCode code = DogStatusTransitionValidator.resolveWorkflowCode(dog.getDogStatus());
        return FeedingStageCode.fromDogStatusCode(code);
    }

    private void applyAuditOnCreate(FeedingPlan plan) {
        LocalDateTime now = DateUtil.now();
        String user = currentUsername();
        plan.setCreatedAt(now);
        plan.setCreatedBy(user);
        plan.setUpdatedAt(now);
        plan.setUpdatedBy(user);
    }

    private void applyAuditOnUpdate(FeedingPlan plan) {
        plan.setUpdatedAt(DateUtil.now());
        plan.setUpdatedBy(currentUsername());
    }

    @Override
    public DogFeedingStatisticsResponseDto getFeedingStatistics() {
        LocalDateTime atTime = DateUtil.now();
        Map<Long, FeedingMacroSummaryDto> planMacroCache = new HashMap<>();

        Map<Long, StatusAccumulator> byStatus = new HashMap<>();
        for (DogStatus st : dogStatusRepository.findAll(Sort.by(Sort.Direction.ASC, "id"))) {
            byStatus.put(st.getId(), new StatusAccumulator(st.getId(), st.getStatusName()));
        }

        long totalLiving = 0;
        BigDecimal grandCost = BigDecimal.ZERO;
        FeedingMacroSummaryDto grandMacro = emptyMacro();

        List<Dog> all = dogRepository.findAll();
        for (Dog dog : all) {
            if (dog.isDeath()) {
                continue;
            }
            totalLiving++;
            if (dog.getDogStatus() == null) {
                continue;
            }
            Long statusId = dog.getDogStatus().getId();
            StatusAccumulator acc = byStatus.computeIfAbsent(
                    statusId,
                    id -> new StatusAccumulator(id, dog.getDogStatus().getStatusName()));
            acc.dogCount++;

            FeedingPlan plan = resolveCurrentPlanForDog(dog.getDogCode(), atTime);
            if (plan == null) {
                continue;
            }
            BigDecimal dailyCost = plan.getDailyCostCap() != null ? plan.getDailyCostCap() : BigDecimal.ZERO;
            grandCost = grandCost.add(dailyCost);
            acc.totalDailyCost = acc.totalDailyCost.add(dailyCost);

            FeedingMacroSummaryDto macro = planMacroCache.computeIfAbsent(plan.getId(), pid -> {
                List<FeedingMealItem> items = feedingMealItemRepository.findByFeedingMeal_FeedingPlan_Id(pid);
                return feedingPlanMapper.summarize(items);
            });
            grandMacro = addMacros(grandMacro, macro);
            acc.dailyPortion = addMacros(acc.dailyPortion, macro);
        }

        List<DogStatusFeedingStatsDto> rows = new ArrayList<>();
        for (StatusAccumulator acc : byStatus.values()) {
            rows.add(new DogStatusFeedingStatsDto(
                    acc.statusId,
                    acc.statusName,
                    acc.dogCount,
                    acc.totalDailyCost,
                    acc.dailyPortion));
        }
        rows.sort(Comparator.comparing(DogStatusFeedingStatsDto::getDogStatusId, Comparator.nullsLast(Long::compareTo)));

        return new DogFeedingStatisticsResponseDto(totalLiving, grandCost, grandMacro, rows);
    }

    private static FeedingMacroSummaryDto emptyMacro() {
        BigDecimal z = BigDecimal.ZERO;
        return new FeedingMacroSummaryDto(z, z, z, z, z);
    }

    private static FeedingMacroSummaryDto addMacros(FeedingMacroSummaryDto a, FeedingMacroSummaryDto b) {
        if (b == null) {
            return a;
        }
        return new FeedingMacroSummaryDto(
                a.getTotalWeightG().add(b.getTotalWeightG()),
                a.getTotalProteinG().add(b.getTotalProteinG()),
                a.getTotalFatG().add(b.getTotalFatG()),
                a.getTotalCarbG().add(b.getTotalCarbG()),
                a.getTotalFiberG().add(b.getTotalFiberG()));
    }

    private static final class StatusAccumulator {
        final Long statusId;
        final String statusName;
        long dogCount;
        BigDecimal totalDailyCost = BigDecimal.ZERO;
        FeedingMacroSummaryDto dailyPortion = emptyMacro();

        StatusAccumulator(Long statusId, String statusName) {
            this.statusId = statusId;
            this.statusName = statusName;
        }
    }

    private static String currentUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getName() != null) {
            return auth.getName();
        }
        return "";
    }
}
