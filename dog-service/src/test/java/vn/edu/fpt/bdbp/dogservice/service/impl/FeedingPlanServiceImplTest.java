package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.data.domain.Sort;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.*;
import vn.edu.fpt.bdbp.dogservice.entity.*;
import vn.edu.fpt.bdbp.dogservice.mapper.FeedingPlanMapper;
import vn.edu.fpt.bdbp.dogservice.repository.*;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogStatusCode;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingAssignmentScopeType;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingStageCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class FeedingPlanServiceImplTest {

    @Mock
    private FeedingPlanRepository feedingPlanRepository;
    @Mock
    private FeedingMealRepository feedingMealRepository;
    @Mock
    private FeedingMealItemRepository feedingMealItemRepository;
    @Mock
    private FeedingPlanAssignmentRepository assignmentRepository;
    @Mock
    private DogRepository dogRepository;
    @Mock
    private DogStatusRepository dogStatusRepository;
    @Mock
    private FeedingPlanMapper feedingPlanMapper;

    @InjectMocks
    private FeedingPlanServiceImpl feedingPlanService;

    @Test
    void listPlans_noStage_usesFindAll() {
        when(feedingPlanRepository.findAll()).thenReturn(Collections.emptyList());
        assertTrue(feedingPlanService.listPlans(null).isEmpty());
    }

    @Test
    void listPlans_withStage_usesQuery() {
        when(feedingPlanRepository.findByStageCodeOrderByIdDesc(FeedingStageCode.PUPPY))
                .thenReturn(Collections.emptyList());
        assertTrue(feedingPlanService.listPlans(FeedingStageCode.PUPPY).isEmpty());
    }

    @Test
    void getPlanDetail_emptyMeals() {
        FeedingPlan plan = new FeedingPlan();
        plan.setId(1L);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        when(feedingMealRepository.findByFeedingPlan_IdOrderByDisplayOrderAsc(1L)).thenReturn(Collections.emptyList());

        FeedingPlanResponseDto pr = new FeedingPlanResponseDto();
        when(feedingPlanMapper.toPlanResponse(plan)).thenReturn(pr);
        when(feedingPlanMapper.summarize(anyList())).thenReturn(
                new FeedingMacroSummaryDto(
                        BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO));

        FeedingPlanDetailResponseDto detail = feedingPlanService.getPlanDetail(1L);
        assertNotNull(detail);
        assertEquals(pr, detail.getPlan());
        assertTrue(detail.getMeals().isEmpty());
    }

    @Test
    void getPlanDetail_planNotFound_throws() {
        when(feedingPlanRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(BadRequestException.class, () -> feedingPlanService.getPlanDetail(99L));
    }

    @Test
    void createPlan_effectiveFromNull_throws() {
        FeedingPlanCreateDto dto = new FeedingPlanCreateDto();
        dto.setStageCode(FeedingStageCode.PUPPY);
        dto.setPlanName("P");
        dto.setEffectiveFrom(null);
        assertThrows(BadRequestException.class, () -> feedingPlanService.createPlan(dto));
    }

    @Test
    void createPlan_effectiveRangeInvalid_throws() {
        LocalDateTime t = LocalDateTime.now();
        FeedingPlanCreateDto dto = new FeedingPlanCreateDto();
        dto.setStageCode(FeedingStageCode.PUPPY);
        dto.setPlanName("P");
        dto.setEffectiveFrom(t);
        dto.setEffectiveTo(t.minusHours(1));
        assertThrows(BadRequestException.class, () -> feedingPlanService.createPlan(dto));
    }

    @Test
    void updatePlan_notFound_throws() {
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.empty());
        FeedingPlanUpdateDto dto = new FeedingPlanUpdateDto();
        dto.setStageCode(FeedingStageCode.PUPPY);
        dto.setPlanName("P");
        LocalDateTime t = LocalDateTime.now();
        dto.setEffectiveFrom(t);
        dto.setEffectiveTo(t.plusDays(1));
        assertThrows(BadRequestException.class, () -> feedingPlanService.updatePlan(1L, dto));
    }

    @Test
    void updatePlan_whenActive_throws() {
        FeedingPlan plan = new FeedingPlan();
        plan.setId(1L);
        plan.setActive(true);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        FeedingPlanUpdateDto dto = new FeedingPlanUpdateDto();
        dto.setStageCode(FeedingStageCode.PUPPY);
        dto.setPlanName("P");
        LocalDateTime t = LocalDateTime.now();
        dto.setEffectiveFrom(t);
        dto.setEffectiveTo(t.plusDays(1));
        assertThrows(BadRequestException.class, () -> feedingPlanService.updatePlan(1L, dto));
    }

    @Test
    void createPlan_success() {
        LocalDateTime t = LocalDateTime.now();
        FeedingPlanCreateDto dto = new FeedingPlanCreateDto();
        dto.setStageCode(FeedingStageCode.PUPPY);
        dto.setPlanName("P");
        dto.setEffectiveFrom(t);
        dto.setEffectiveTo(t.plusDays(30));
        FeedingPlan entity = new FeedingPlan();
        when(feedingPlanMapper.toEntity(dto)).thenReturn(entity);
        when(feedingPlanRepository.save(entity)).thenReturn(entity);
        when(feedingPlanMapper.toPlanResponse(entity)).thenReturn(new FeedingPlanResponseDto());

        assertNotNull(feedingPlanService.createPlan(dto));
        verify(feedingPlanRepository).save(entity);
    }

    @Test
    void updatePlan_success_whenInactive() {
        LocalDateTime t = LocalDateTime.now();
        FeedingPlan plan = new FeedingPlan();
        plan.setId(1L);
        plan.setActive(false);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        FeedingPlanUpdateDto dto = new FeedingPlanUpdateDto();
        dto.setStageCode(FeedingStageCode.PUPPY);
        dto.setPlanName("P2");
        dto.setEffectiveFrom(t);
        dto.setEffectiveTo(t.plusDays(1));
        when(feedingPlanRepository.save(plan)).thenReturn(plan);
        when(feedingPlanMapper.toPlanResponse(plan)).thenReturn(new FeedingPlanResponseDto());

        feedingPlanService.updatePlan(1L, dto);

        verify(feedingPlanMapper).applyPlanUpdate(plan, dto);
        verify(feedingPlanRepository).save(plan);
    }

    @Test
    void activatePlan_closesOtherActivePlans() {
        LocalDateTime t = LocalDateTime.now();
        FeedingPlan active = new FeedingPlan();
        active.setId(1L);
        active.setStageCode(FeedingStageCode.PUPPY);
        active.setEffectiveFrom(t.minusDays(10));
        FeedingPlan other = new FeedingPlan();
        other.setId(2L);
        other.setStageCode(FeedingStageCode.PUPPY);
        other.setActive(true);
        other.setEffectiveTo(null);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(active));
        when(feedingPlanRepository.findByStageCodeOrderByIdDesc(FeedingStageCode.PUPPY)).thenReturn(List.of(active, other));
        when(feedingPlanRepository.save(any(FeedingPlan.class))).thenAnswer(inv -> inv.getArgument(0));
        when(feedingPlanMapper.toPlanResponse(any())).thenReturn(new FeedingPlanResponseDto());

        FeedingPlanActivateDto dto = new FeedingPlanActivateDto();
        dto.setEffectiveFrom(t);
        dto.setEffectiveTo(t.plusDays(60));

        feedingPlanService.activatePlan(1L, dto);

        assertFalse(other.isActive());
        verify(feedingPlanRepository, atLeastOnce()).save(other);
    }

    @Test
    void getPlanDetail_withMealsAndItems() {
        FeedingPlan plan = new FeedingPlan();
        plan.setId(1L);
        FeedingMeal meal = new FeedingMeal();
        meal.setId(10L);
        FeedingMealItem item = new FeedingMealItem();
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        when(feedingMealRepository.findByFeedingPlan_IdOrderByDisplayOrderAsc(1L)).thenReturn(List.of(meal));
        when(feedingMealItemRepository.findByFeedingMeal_IdOrderByIdAsc(10L)).thenReturn(List.of(item));
        when(feedingPlanMapper.toPlanResponse(plan)).thenReturn(new FeedingPlanResponseDto());
        when(feedingPlanMapper.toMealItemResponses(anyList())).thenReturn(Collections.emptyList());
        when(feedingPlanMapper.toMealResponse(eq(meal), anyList())).thenReturn(new FeedingMealResponseDto());
        when(feedingPlanMapper.summarize(anyList())).thenReturn(
                new FeedingMacroSummaryDto(BigDecimal.ONE, BigDecimal.ONE, BigDecimal.ONE, BigDecimal.ONE, BigDecimal.ONE));

        FeedingPlanDetailResponseDto detail = feedingPlanService.getPlanDetail(1L);

        assertNotNull(detail);
        assertEquals(1, detail.getMeals().size());
    }

    @Test
    void createMeal_success() {
        FeedingPlan plan = new FeedingPlan();
        plan.setId(1L);
        plan.setActive(false);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        when(feedingMealRepository.findByFeedingPlan_IdOrderByDisplayOrderAsc(1L)).thenReturn(Collections.emptyList());
        FeedingMeal saved = new FeedingMeal();
        saved.setId(5L);
        when(feedingMealRepository.save(any(FeedingMeal.class))).thenReturn(saved);
        when(feedingPlanMapper.toMealResponse(eq(saved), anyList())).thenReturn(new FeedingMealResponseDto());

        FeedingMealCreateDto dto = new FeedingMealCreateDto();
        dto.setMealName("Sáng");
        dto.setMealTime(LocalTime.of(7, 0));
        dto.setDisplayOrder(1);

        assertNotNull(feedingPlanService.createMeal(1L, dto));
    }

    @Test
    void createMeal_planActive_throws() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(true);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        FeedingMealCreateDto dto = new FeedingMealCreateDto();
        dto.setMealName("Sáng");
        dto.setMealTime(LocalTime.of(7, 0));
        dto.setDisplayOrder(1);
        assertThrows(BadRequestException.class, () -> feedingPlanService.createMeal(1L, dto));
    }

    @Test
    void createMeal_duplicateMealTime_throws() {
        FeedingPlan plan = new FeedingPlan();
        plan.setId(1L);
        plan.setActive(false);
        FeedingMeal existing = new FeedingMeal();
        existing.setMealTime(LocalTime.of(7, 0));
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        when(feedingMealRepository.findByFeedingPlan_IdOrderByDisplayOrderAsc(1L)).thenReturn(List.of(existing));
        FeedingMealCreateDto dto = new FeedingMealCreateDto();
        dto.setMealName("Trưa");
        dto.setMealTime(LocalTime.of(7, 0));
        dto.setDisplayOrder(2);
        assertThrows(BadRequestException.class, () -> feedingPlanService.createMeal(1L, dto));
    }

    @Test
    void updateMeal_success() {
        FeedingPlan plan = new FeedingPlan();
        plan.setId(1L);
        plan.setActive(false);
        FeedingMeal meal = new FeedingMeal();
        meal.setId(9L);
        meal.setFeedingPlan(plan);
        meal.setMealTime(LocalTime.of(8, 0));
        when(feedingMealRepository.findById(9L)).thenReturn(Optional.of(meal));
        when(feedingMealRepository.findByFeedingPlan_IdOrderByDisplayOrderAsc(1L)).thenReturn(List.of(meal));
        when(feedingMealRepository.save(meal)).thenReturn(meal);
        when(feedingMealItemRepository.findByFeedingMeal_IdOrderByIdAsc(9L)).thenReturn(Collections.emptyList());
        when(feedingPlanMapper.toMealItemResponses(anyList())).thenReturn(Collections.emptyList());
        when(feedingPlanMapper.toMealResponse(eq(meal), anyList())).thenReturn(new FeedingMealResponseDto());

        FeedingMealUpdateDto dto = new FeedingMealUpdateDto();
        dto.setMealName("Sáng");
        dto.setMealTime(LocalTime.of(9, 0));
        dto.setDisplayOrder(1);

        assertNotNull(feedingPlanService.updateMeal(9L, dto));
    }

    @Test
    void deleteMeal_success() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(false);
        FeedingMeal meal = new FeedingMeal();
        meal.setId(3L);
        meal.setFeedingPlan(plan);
        when(feedingMealRepository.findById(3L)).thenReturn(Optional.of(meal));
        when(feedingMealItemRepository.findByFeedingMeal_IdOrderByIdAsc(3L)).thenReturn(Collections.emptyList());

        feedingPlanService.deleteMeal(3L);

        verify(feedingMealRepository).delete(meal);
    }

    @Test
    void createMealItem_negativeNutrition_throws() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(false);
        FeedingMeal meal = new FeedingMeal();
        meal.setFeedingPlan(plan);
        when(feedingMealRepository.findById(1L)).thenReturn(Optional.of(meal));
        FeedingMealItemCreateDto dto = new FeedingMealItemCreateDto();
        dto.setItemName("Thịt");
        dto.setWeightG(BigDecimal.valueOf(-1));
        dto.setProteinG(BigDecimal.ZERO);
        dto.setFatG(BigDecimal.ZERO);
        dto.setCarbG(BigDecimal.ZERO);
        dto.setFiberG(BigDecimal.ZERO);
        assertThrows(BadRequestException.class, () -> feedingPlanService.createMealItem(1L, dto));
    }

    @Test
    void createMealItem_success() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(false);
        FeedingMeal meal = new FeedingMeal();
        meal.setFeedingPlan(plan);
        when(feedingMealRepository.findById(1L)).thenReturn(Optional.of(meal));
        FeedingMealItem saved = new FeedingMealItem();
        when(feedingMealItemRepository.save(any(FeedingMealItem.class))).thenReturn(saved);
        when(feedingPlanMapper.toMealItemResponse(saved)).thenReturn(new FeedingMealItemResponseDto());
        FeedingMealItemCreateDto dto = new FeedingMealItemCreateDto();
        dto.setItemName("Thịt");
        dto.setWeightG(BigDecimal.TEN);
        dto.setProteinG(BigDecimal.ONE);
        dto.setFatG(BigDecimal.ONE);
        dto.setCarbG(BigDecimal.ONE);
        dto.setFiberG(BigDecimal.ONE);

        assertNotNull(feedingPlanService.createMealItem(1L, dto));
    }

    @Test
    void deleteMealItem_success() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(false);
        FeedingMeal meal = new FeedingMeal();
        meal.setFeedingPlan(plan);
        FeedingMealItem item = new FeedingMealItem();
        item.setFeedingMeal(meal);
        when(feedingMealItemRepository.findById(7L)).thenReturn(Optional.of(item));

        feedingPlanService.deleteMealItem(7L);

        verify(feedingMealItemRepository).delete(item);
    }

    @Test
    void createAssignment_planNotActive_throws() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(false);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        FeedingPlanAssignmentCreateDto dto = assignmentDto(FeedingAssignmentScopeType.DOG);
        assertThrows(BadRequestException.class, () -> feedingPlanService.createAssignment(dto));
    }

    @Test
    void createAssignment_dogScope_missingDogCode_throws() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(true);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        FeedingPlanAssignmentCreateDto dto = assignmentDto(FeedingAssignmentScopeType.DOG);
        dto.setDogCode("  ");
        assertThrows(BadRequestException.class, () -> feedingPlanService.createAssignment(dto));
    }

    @Test
    void createAssignment_dogScope_extraStatusId_throws() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(true);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        FeedingPlanAssignmentCreateDto dto = assignmentDto(FeedingAssignmentScopeType.DOG);
        dto.setDogCode("D1");
        dto.setDogStatusId(5L);
        assertThrows(BadRequestException.class, () -> feedingPlanService.createAssignment(dto));
    }

    @Test
    void createAssignment_dogScope_dogNotFound_throws() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(true);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        when(dogRepository.findByDogCode("D1")).thenReturn(null);
        FeedingPlanAssignmentCreateDto dto = assignmentDto(FeedingAssignmentScopeType.DOG);
        dto.setDogCode("D1");
        assertThrows(BadRequestException.class, () -> feedingPlanService.createAssignment(dto));
    }

    @Test
    void createAssignment_dogScope_success() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(true);
        Dog dog = new Dog();
        dog.setDogCode("D1");
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(assignmentRepository.findActiveByDogCode(eq(FeedingAssignmentScopeType.DOG), eq("D1")))
                .thenReturn(Collections.emptyList());
        FeedingPlanAssignment saved = new FeedingPlanAssignment();
        when(assignmentRepository.save(any(FeedingPlanAssignment.class))).thenReturn(saved);
        when(feedingPlanMapper.toAssignmentResponse(saved)).thenReturn(new FeedingPlanAssignmentResponseDto());

        FeedingPlanAssignmentCreateDto dto = assignmentDto(FeedingAssignmentScopeType.DOG);
        dto.setDogCode("D1");

        assertNotNull(feedingPlanService.createAssignment(dto));
        verify(assignmentRepository).save(any(FeedingPlanAssignment.class));
    }

    @Test
    void createAssignment_statusScope_missingStatus_throws() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(true);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        FeedingPlanAssignmentCreateDto dto = assignmentDto(FeedingAssignmentScopeType.DOG_STATUS);
        dto.setDogStatusId(null);
        assertThrows(BadRequestException.class, () -> feedingPlanService.createAssignment(dto));
    }

    @Test
    void createAssignment_statusScope_extraDogCode_throws() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(true);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        FeedingPlanAssignmentCreateDto dto = assignmentDto(FeedingAssignmentScopeType.DOG_STATUS);
        dto.setDogStatusId(5L);
        dto.setDogCode("X");
        assertThrows(BadRequestException.class, () -> feedingPlanService.createAssignment(dto));
    }

    @Test
    void createAssignment_statusScope_success() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(true);
        DogStatus st = new DogStatus();
        st.setId(5L);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        when(dogStatusRepository.findById(5L)).thenReturn(Optional.of(st));
        when(assignmentRepository.findActiveByStatusId(eq(FeedingAssignmentScopeType.DOG_STATUS), eq(5L)))
                .thenReturn(Collections.emptyList());
        FeedingPlanAssignment saved = new FeedingPlanAssignment();
        when(assignmentRepository.save(any(FeedingPlanAssignment.class))).thenReturn(saved);
        when(feedingPlanMapper.toAssignmentResponse(saved)).thenReturn(new FeedingPlanAssignmentResponseDto());

        FeedingPlanAssignmentCreateDto dto = assignmentDto(FeedingAssignmentScopeType.DOG_STATUS);

        assertNotNull(feedingPlanService.createAssignment(dto));
    }

    @Test
    void createAssignment_invalidScope_throws() {
        FeedingPlan plan = new FeedingPlan();
        plan.setActive(true);
        when(feedingPlanRepository.findById(1L)).thenReturn(Optional.of(plan));
        FeedingPlanAssignmentCreateDto dto = assignmentDto(FeedingAssignmentScopeType.DOG);
        dto.setScopeType(null);
        assertThrows(BadRequestException.class, () -> feedingPlanService.createAssignment(dto));
    }

    @Test
    void getCurrentPlanForDog_dogNotFound_throws() {
        when(dogRepository.findByDogCode("X")).thenReturn(null);
        assertThrows(BadRequestException.class, () -> feedingPlanService.getCurrentPlanForDog("X", LocalDateTime.now()));
    }

    @Test
    void getCurrentPlanForDog_noPlan_detailNull() {
        Dog dog = new Dog();
        dog.setDogCode("D1");
        dog.setName("A");
        DogStatus st = new DogStatus();
        st.setId(1L);
        st.setStatusName(DogStatusCode.PUPPY.getLabel());
        dog.setDogStatus(st);
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(assignmentRepository.findActiveDogAssignments(any(), eq("D1"), any())).thenReturn(Collections.emptyList());
        when(assignmentRepository.findActiveStatusAssignments(any(), eq(1L), any())).thenReturn(Collections.emptyList());
        when(feedingPlanRepository.findActiveByStageAndTime(any(), any())).thenReturn(Collections.emptyList());

        DogCurrentFeedingPlanResponseDto res = feedingPlanService.getCurrentPlanForDog("D1", LocalDateTime.now());

        assertEquals("D1", res.getDogCode());
        assertNull(res.getCurrentPlan());
    }

    @Test
    void resolveCurrentPlanForDog_dogNull_returnsNull() {
        when(dogRepository.findByDogCode("X")).thenReturn(null);
        assertNull(feedingPlanService.resolveCurrentPlanForDog("X", LocalDateTime.now()));
    }

    @Test
    void resolveCurrentPlanForDog_dogAssignmentWins() {
        Dog dog = new Dog();
        dog.setDogCode("D1");
        dog.setDogStatus(status(DogStatusCode.PUPPY));
        FeedingPlan p = new FeedingPlan();
        p.setId(3L);
        FeedingPlanAssignment a = new FeedingPlanAssignment();
        a.setFeedingPlan(p);
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(assignmentRepository.findActiveDogAssignments(eq(FeedingAssignmentScopeType.DOG), eq("D1"), any()))
                .thenReturn(List.of(a));

        assertSame(p, feedingPlanService.resolveCurrentPlanForDog("D1", LocalDateTime.now()));
    }

    @Test
    void resolveCurrentPlanForDog_fallbackStagePlan() {
        Dog dog = new Dog();
        dog.setDogCode("D1");
        dog.setDogStatus(status(DogStatusCode.PUPPY));
        FeedingPlan p = new FeedingPlan();
        p.setId(8L);
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(assignmentRepository.findActiveDogAssignments(any(), any(), any())).thenReturn(Collections.emptyList());
        when(assignmentRepository.findActiveStatusAssignments(any(), any(), any())).thenReturn(Collections.emptyList());
        when(feedingPlanRepository.findActiveByStageAndTime(eq(FeedingStageCode.PUPPY), any())).thenReturn(List.of(p));

        assertSame(p, feedingPlanService.resolveCurrentPlanForDog("D1", LocalDateTime.now()));
    }

    @Test
    void getFeedingStatistics_countsLivingAndSkipsDeath() {
        DogStatus st = status(DogStatusCode.PUPPY);
        st.setId(1L);
        Dog alive = new Dog();
        alive.setDogCode("A");
        alive.setDeath(false);
        alive.setDogStatus(st);
        Dog dead = new Dog();
        dead.setDeath(true);
        when(dogStatusRepository.findAll(any(Sort.class))).thenReturn(List.of(st));
        when(dogRepository.findAll()).thenReturn(List.of(alive, dead));
        when(dogRepository.findByDogCode("A")).thenReturn(alive);
        when(assignmentRepository.findActiveDogAssignments(any(), any(), any())).thenReturn(Collections.emptyList());
        when(assignmentRepository.findActiveStatusAssignments(any(), any(), any())).thenReturn(Collections.emptyList());
        when(feedingPlanRepository.findActiveByStageAndTime(any(), any())).thenReturn(Collections.emptyList());

        DogFeedingStatisticsResponseDto stats = feedingPlanService.getFeedingStatistics();

        assertEquals(1L, stats.getTotalDogs());
    }

    @Test
    void getFeedingStatistics_withPlan_aggregatesCostAndMacros() {
        DogStatus st = status(DogStatusCode.PUPPY);
        st.setId(1L);
        Dog alive = new Dog();
        alive.setDogCode("A");
        alive.setDeath(false);
        alive.setDogStatus(st);
        FeedingPlan plan = new FeedingPlan();
        plan.setId(10L);
        plan.setDailyCostCap(new BigDecimal("100.00"));
        when(dogStatusRepository.findAll(any(Sort.class))).thenReturn(List.of(st));
        when(dogRepository.findAll()).thenReturn(List.of(alive));
        when(dogRepository.findByDogCode("A")).thenReturn(alive);
        when(assignmentRepository.findActiveDogAssignments(any(), any(), any())).thenReturn(Collections.emptyList());
        when(assignmentRepository.findActiveStatusAssignments(any(), any(), any())).thenReturn(Collections.emptyList());
        when(feedingPlanRepository.findActiveByStageAndTime(eq(FeedingStageCode.PUPPY), any())).thenReturn(List.of(plan));
        FeedingMealItem item = new FeedingMealItem();
        when(feedingMealItemRepository.findByFeedingMeal_FeedingPlan_Id(10L)).thenReturn(List.of(item));
        when(feedingPlanMapper.summarize(anyList())).thenReturn(
                new FeedingMacroSummaryDto(BigDecimal.TEN, BigDecimal.ONE, BigDecimal.ONE, BigDecimal.ONE, BigDecimal.ONE));

        DogFeedingStatisticsResponseDto stats = feedingPlanService.getFeedingStatistics();

        assertTrue(stats.getGrandTotalDailyCost().compareTo(BigDecimal.ZERO) > 0);
    }

    private static FeedingPlanAssignmentCreateDto assignmentDto(FeedingAssignmentScopeType scope) {
        LocalDateTime t = LocalDateTime.now();
        FeedingPlanAssignmentCreateDto dto = new FeedingPlanAssignmentCreateDto();
        dto.setScopeType(scope);
        dto.setFeedingPlanId(1L);
        dto.setEffectiveFrom(t);
        dto.setEffectiveTo(t.plusDays(30));
        if (scope == FeedingAssignmentScopeType.DOG_STATUS) {
            dto.setDogStatusId(5L);
        }
        return dto;
    }

    private static DogStatus status(DogStatusCode code) {
        DogStatus s = new DogStatus();
        s.setId((long) code.ordinal());
        s.setStatusName(code.getLabel());
        return s;
    }
}
