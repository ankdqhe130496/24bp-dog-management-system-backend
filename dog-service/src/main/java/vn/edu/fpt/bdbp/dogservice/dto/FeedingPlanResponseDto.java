package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingCostMode;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingStageCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeedingPlanResponseDto {
    private Long id;
    private FeedingStageCode stageCode;
    private String stageLabel;
    private String planName;
    private BigDecimal dailyKcalTarget;
    private BigDecimal dailyCostCap;
    private FeedingCostMode costMode;
    private String decisionNo;
    private String decisionNote;
    private LocalDateTime effectiveFrom;
    private LocalDateTime effectiveTo;
    private boolean active;
}
