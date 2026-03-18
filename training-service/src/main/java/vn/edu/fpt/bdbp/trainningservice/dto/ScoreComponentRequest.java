package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ScoreComponentRequest {

    @NotBlank(message = "Tên không được để trống")
    private String name;

    @NotNull
    @Min(value = 0, message = "Weight >= 0")
    @Max(value = 10, message = "Weight <= 10")
    private Double weight;

    @NotNull
    @Positive(message = "Max score phải > 0")
    private Double maxScore;

    private Boolean required;
}