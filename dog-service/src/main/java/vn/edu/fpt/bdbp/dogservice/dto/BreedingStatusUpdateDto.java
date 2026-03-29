package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.entity.BreedingStatusCode;

@Getter
@Setter
public class BreedingStatusUpdateDto {

    @NotNull
    private BreedingStatusCode code;

    @NotBlank
    private String name;
}

