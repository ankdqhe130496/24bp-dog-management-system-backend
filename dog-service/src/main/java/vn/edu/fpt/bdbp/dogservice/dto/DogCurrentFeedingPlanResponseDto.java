package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DogCurrentFeedingPlanResponseDto {
    private String dogCode;
    private String dogName;
    private Long dogStatusId;
    private String dogStatusName;
    private FeedingPlanDetailResponseDto currentPlan;
}
