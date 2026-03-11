package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class DogWeightCreateDto {
    @NotNull
    private LocalDate weightDate;

    @NotNull
    private BigDecimal weight;
}
