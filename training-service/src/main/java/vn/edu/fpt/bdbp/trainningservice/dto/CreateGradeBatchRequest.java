package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class CreateGradeBatchRequest {
    @NotEmpty(message = "{grade.dogs.required}")
    @Valid
    private List<DogGradeRequest> dogs;

    @NotNull(message = "{grade.major.required}")
    private Long majorId;

    @NotNull(message = "{grade.semester.required}")
    private Long semesterId;
}