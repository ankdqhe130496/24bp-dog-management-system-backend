package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Thống kê khẩu phần / chi phí dự kiến theo ngày, gom theo trạng thái chó (chó còn sống).
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DogStatusFeedingStatsDto {
    private Long dogStatusId;
    private String statusName;
    /** Số chó còn sống. */
    private long dogCount;
    /** Tổng trần chi phí/ngày (daily_cost_cap) theo kế hoạch đang áp dụng cho từng chó. */
    private BigDecimal totalDailyCost;
    /** Tổng khẩu phần (khối lượng) trong một ngày = cộng dồn khẩu phần kế hoạch của từng chó. */
    private FeedingMacroSummaryDto dailyPortionTotals;
}
