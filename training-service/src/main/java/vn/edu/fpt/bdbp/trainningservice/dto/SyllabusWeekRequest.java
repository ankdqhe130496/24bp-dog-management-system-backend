package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class SyllabusWeekRequest {
    @NotNull(message = "{syllabus.week.number.required}")
    @Min(value = 1, message = "{syllabus.week.number.min}")
    private Integer weekNumber;

    @NotBlank(message = "{syllabus.week.topic.required}")
    private String topic;

    private String content;

    @Valid
    private List<SlotRequest> slots;
}