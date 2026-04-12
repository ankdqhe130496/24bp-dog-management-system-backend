package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DogFeedingStatisticsResponseDto {
    /** Tổng số chó còn sống. */
    private long totalDogs;
    /** Tổng trần chi phí/ngày toàn hệ thống (cộng daily_cost_cap theo từng chó). */
    private BigDecimal grandTotalDailyCost;
    /** Tổng khẩu phần/ngày (cộng theo kế hoạch áp dụng cho từng chó). */
    private FeedingMacroSummaryDto grandTotalDailyPortion;
    private List<DogStatusFeedingStatsDto> byDogStatus;
}
