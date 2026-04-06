package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Mỗi lần đo phải có đủ cân nặng và chiều cao (không cho chỉ nhập một trong hai).
 */
@Getter
@Setter
public class DogMeasurementCreateDto {

    /**
     * Thời điểm đo thực tế. Bỏ qua hoặc null → server dùng thời điểm hiện tại (lúc gọi API).
     */
    private LocalDateTime measuredAt;

    @NotNull
    private BigDecimal weight;

    @NotNull
    private BigDecimal height;

    private String note;
}
