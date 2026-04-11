package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingStageCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class FeedingPlanUpdateDto {
    @NotNull
    private FeedingStageCode stageCode;
    @NotBlank
    private String planName;
    private BigDecimal dailyKcalTarget;
    private BigDecimal dailyCostCap;
    private String decisionNo;
    private String decisionNote;
    @NotNull
    private LocalDateTime effectiveFrom;
    private LocalDateTime effectiveTo;
}
