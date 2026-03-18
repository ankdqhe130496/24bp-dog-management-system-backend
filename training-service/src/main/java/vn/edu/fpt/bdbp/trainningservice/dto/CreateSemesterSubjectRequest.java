package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateSemesterSubjectRequest {

    @NotNull
    private Long semesterId;

    @NotNull
    private Long subjectId;

    private Long majorId; // optional
}