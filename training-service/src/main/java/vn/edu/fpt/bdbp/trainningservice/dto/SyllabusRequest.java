package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusComponent;

import java.util.ArrayList;
import java.util.List;

@Data
public class SyllabusRequest {

    @NotBlank(message = "{syllabus.title.required}")
    private String title;

    private String description;

    @NotBlank(message = "{syllabus.objectives.required}")
    private String objectives;

    @NotBlank(message = "{syllabus.assessment.required}")
    private String assessment;

    @NotNull(message = "{syllabus.subjectId.required}")
    private Long subjectId;

    @Valid
    private List<SyllabusComponentRequest> components;

    @Valid
    private List<SyllabusWeekRequest> weeks;
}