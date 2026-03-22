package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class FeedingLevelCreateDto {

    @NotBlank
    private String nameFeedingLevel;

    private BigDecimal cost;
}
