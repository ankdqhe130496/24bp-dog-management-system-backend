package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingAssignmentScopeType;

import java.time.LocalDateTime;

@Getter
@Setter
public class FeedingPlanAssignmentCreateDto {
    @NotNull
    private FeedingAssignmentScopeType scopeType;
    /** Bắt buộc khi scopeType = DOG_STATUS */
    private Long dogStatusId;
    /** Bắt buộc khi scopeType = DOG */
    private String dogCode;
    @NotNull
    private Long feedingPlanId;
    @NotNull
    private LocalDateTime effectiveFrom;
    private LocalDateTime effectiveTo;
}
