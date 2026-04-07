package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BreedCreateDto {

    @NotBlank
    private String breedName;

    private String description;
}
