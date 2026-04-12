package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
    @Size(max = 200)
    private String planName;

    @DecimalMin(value = "0", inclusive = true)
    @Digits(integer = 16, fraction = 2)
    private BigDecimal dailyCostCap;

    @Size(max = 100)
    private String decisionNo;
    @Size(max = 500)
    private String decisionNote;
    @NotNull
    private LocalDateTime effectiveFrom;
    private LocalDateTime effectiveTo;
}
