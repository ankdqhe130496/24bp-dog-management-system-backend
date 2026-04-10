package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeedingMacroSummaryDto {
    private BigDecimal totalWeightG;
    private BigDecimal totalProteinG;
    private BigDecimal totalFatG;
    private BigDecimal totalCarbG;
    private BigDecimal totalFiberG;
}
