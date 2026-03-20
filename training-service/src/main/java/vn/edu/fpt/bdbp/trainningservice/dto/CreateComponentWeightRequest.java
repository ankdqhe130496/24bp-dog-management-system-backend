package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateComponentWeightRequest {
    @NotNull
    private Long componentId;
    @NotNull
    private int weight;
}