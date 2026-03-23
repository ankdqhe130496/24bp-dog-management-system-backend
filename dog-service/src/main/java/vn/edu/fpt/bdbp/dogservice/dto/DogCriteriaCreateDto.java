package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DogCriteriaCreateDto {

    @NotNull(message = "criteriaId is required")
    private Long criteriaId;

    @NotNull(message = "scoreScale is required")
    private Integer scoreScale;
}
