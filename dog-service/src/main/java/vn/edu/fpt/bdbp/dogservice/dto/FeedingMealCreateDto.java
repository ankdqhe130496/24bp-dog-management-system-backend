package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
public class FeedingMealCreateDto {
    @NotBlank
    private String mealName;
    private LocalTime mealTime;
    @NotNull
    private Integer displayOrder;
}
