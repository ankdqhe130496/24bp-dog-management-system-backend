package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateComponentWeightRequest {

    @NotNull
    private Long semesterId;

    @NotNull
    private Long componentId;

    @NotNull
    @Min(0)
    @Max(1)
    private Double weight;
}