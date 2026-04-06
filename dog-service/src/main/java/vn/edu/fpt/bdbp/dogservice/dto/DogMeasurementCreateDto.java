package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class DogMeasurementCreateDto {

    @NotNull
    private LocalDateTime measuredAt;

    private BigDecimal weight;

    private BigDecimal height;

    private String note;
}
