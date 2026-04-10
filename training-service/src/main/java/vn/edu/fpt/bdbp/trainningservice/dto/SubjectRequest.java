package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SubjectRequest {

    private Long id; // dùng cho update thì giữ, create thì có thể bỏ

    @Min(value = 1, message = "{subject.weight.min}")
    private int weight;

    @NotBlank(message = "{subject.name.required}")
    private String name;

    private String description; // optional, không cần validate

    @NotNull(message = "{subject.syllabusId.required}")
    private Long syllabusId;
}