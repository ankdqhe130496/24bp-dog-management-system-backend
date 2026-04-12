package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingAssignmentScopeType;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeedingPlanAssignmentResponseDto {
    private Long id;
    private FeedingAssignmentScopeType scopeType;
    private Long dogStatusId;
    private String dogStatusName;
    /** Có giá trị khi scopeType = DOG */
    private String dogCode;
    private Long feedingPlanId;
    private String feedingPlanName;
    private LocalDateTime effectiveFrom;
    private LocalDateTime effectiveTo;
    private boolean active;
}
