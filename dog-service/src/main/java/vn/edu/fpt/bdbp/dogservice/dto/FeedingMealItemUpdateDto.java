package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class FeedingMealItemUpdateDto {
    @NotBlank
    @Size(max = 200)
    private String itemName;

    @DecimalMin(value = "0", inclusive = true)
    @Digits(integer = 10, fraction = 2)
    private BigDecimal weightG;

    @DecimalMin(value = "0", inclusive = true)
    @Digits(integer = 10, fraction = 2)
    private BigDecimal proteinG;

    @DecimalMin(value = "0", inclusive = true)
    @Digits(integer = 10, fraction = 2)
    private BigDecimal fatG;

    @DecimalMin(value = "0", inclusive = true)
    @Digits(integer = 10, fraction = 2)
    private BigDecimal carbG;

    @DecimalMin(value = "0", inclusive = true)
    @Digits(integer = 10, fraction = 2)
    private BigDecimal fiberG;

    @Size(max = 500)
    private String note;
}
