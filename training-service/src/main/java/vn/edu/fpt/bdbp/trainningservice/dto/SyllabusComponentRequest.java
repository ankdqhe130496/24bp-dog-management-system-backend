package vn.edu.fpt.bdbp.trainningservice.dto;


import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class SyllabusComponentRequest {

    @NotBlank(message = "{syllabusComponent.name.required}")
    private String name;

    @DecimalMin(value = "0.0", inclusive = false, message = "{syllabusComponent.weight.min}")
    private Double weight;

    @Valid
    private List<SyllabusComponentRequest> children;
}