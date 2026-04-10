package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class FeedingMealItemUpdateDto {
    @NotBlank
    private String itemName;
    private BigDecimal weightG;
    private BigDecimal proteinG;
    private BigDecimal fatG;
    private BigDecimal carbG;
    private BigDecimal fiberG;
    private String note;
}
