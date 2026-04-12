package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.Getter;

@Data
@Getter
public class DogGradeRequest {
    @NotNull(message = "{dog.id.required}")
    private Long dogId;

    @NotBlank(message = "{dog.code.required}")
    @Pattern(regexp = "^[A-Z0-9]+$", message = "{dog.code.invalid}")
    private String dogCode;

    @NotBlank(message = "{dog.name.required}")
    private String dogName;
}
