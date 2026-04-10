package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeedingPlanDetailResponseDto {
    private FeedingPlanResponseDto plan;
    private List<FeedingMealResponseDto> meals;
    private FeedingMacroSummaryDto macroSummary;
}
