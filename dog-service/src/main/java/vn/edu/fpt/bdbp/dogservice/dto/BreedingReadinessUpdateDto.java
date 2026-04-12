package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.BreedingReadinessStatus;

@Getter
@Setter
public class BreedingReadinessUpdateDto {
    @NotNull
    private BreedingReadinessStatus breedingReadiness;
}
