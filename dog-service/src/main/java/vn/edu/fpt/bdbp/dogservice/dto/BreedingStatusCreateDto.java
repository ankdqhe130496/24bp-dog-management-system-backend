package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BreedingStatusCreateDto {

    @NotBlank
    private String code;

    @NotBlank
    private String name;
}

