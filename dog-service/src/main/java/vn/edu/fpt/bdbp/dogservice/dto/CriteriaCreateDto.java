package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CriteriaCreateDto {

    @NotBlank
    private String criteriaName;

    private String description;

    @NotNull
    @Min(0)
    private Integer maxScore;
}
