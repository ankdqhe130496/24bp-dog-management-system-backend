package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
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

    /** Khớp cột {@code weight} (precision 5, scale 2): &gt; 0, tối đa 999,99. */
    @NotNull
    @Positive(message = "Cân nặng phải lớn hơn 0")
    @Digits(integer = 3, fraction = 2, message = "Cân nặng: tối đa 3 chữ số phần nguyên và 2 chữ số thập phân (≤ 999,99)")
    private BigDecimal weight;

    /** Khớp cột {@code height} (precision 5, scale 2): &gt; 0, tối đa 999,99. */
    @NotNull
    @Positive(message = "Chiều cao phải lớn hơn 0")
    @Digits(integer = 3, fraction = 2, message = "Chiều cao: tối đa 3 chữ số phần nguyên và 2 chữ số thập phân (≤ 999,99)")
    private BigDecimal height;

    @Size(max = 255)
    private String note;
}
