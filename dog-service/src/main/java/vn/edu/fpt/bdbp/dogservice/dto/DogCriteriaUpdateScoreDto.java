package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DogCriteriaUpdateScoreDto {

    @NotNull(message = "scoreScale is required")
    @Min(0)
    private Integer scoreScale;
}
