package vn.edu.fpt.bdbp.dogservice.mapper;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingPlanCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingPlanUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingMealItem;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingPlan;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingPlanAssignment;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingAssignmentScopeType;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingStageCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class FeedingPlanMapperTest {

    private final FeedingPlanMapper mapper = new FeedingPlanMapper();

    @Test
    void toPlanResponse_null_returnsNull() {
        assertNull(mapper.toPlanResponse(null));
    }

    @Test
    void toEntity_and_apply_and_summarize() {
        FeedingPlanCreateDto dto = new FeedingPlanCreateDto();
        dto.setStageCode(FeedingStageCode.PUPPY);
        dto.setPlanName("P");
        dto.setEffectiveFrom(LocalDateTime.now().minusDays(1));
        dto.setEffectiveTo(LocalDateTime.now().plusDays(1));
        FeedingPlan e = mapper.toEntity(dto);
        assertEquals(FeedingStageCode.PUPPY, e.getStageCode());

        FeedingPlanUpdateDto u = new FeedingPlanUpdateDto();
        u.setStageCode(FeedingStageCode.JUVENILE);
        u.setPlanName("J");
        u.setEffectiveFrom(dto.getEffectiveFrom());
        u.setEffectiveTo(dto.getEffectiveTo());
        u.setDailyCostCap(BigDecimal.ZERO);
        mapper.applyPlanUpdate(e, u);
        assertEquals(FeedingStageCode.JUVENILE, e.getStageCode());

        assertNotNull(mapper.summarize(Collections.emptyList()));
        FeedingMealItem item = new FeedingMealItem();
        item.setWeightG(BigDecimal.ONE);
        assertNotNull(mapper.summarize(Collections.singletonList(item)));
    }

    @Test
    void toAssignmentResponse_nullPlanHandled() {
        FeedingPlanAssignment a = new FeedingPlanAssignment();
        a.setId(1L);
        a.setScopeType(FeedingAssignmentScopeType.DOG_STATUS);
        a.setFeedingPlan(null);
        assertNotNull(mapper.toAssignmentResponse(a));
    }
}
