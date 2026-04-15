package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AchievementUpdateDto {
    @NotBlank
    private String title;
    @NotNull
    private LocalDateTime achievedAt;
    private String description;
}
