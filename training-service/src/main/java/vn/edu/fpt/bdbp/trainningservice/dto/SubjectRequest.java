package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SubjectRequest {

    @NotBlank(message = "{subject.name.required}")
    private String name;

    private String description;

    @NotNull(message = "{subject.syllabusId.required}")
    private Long syllabusId;
}