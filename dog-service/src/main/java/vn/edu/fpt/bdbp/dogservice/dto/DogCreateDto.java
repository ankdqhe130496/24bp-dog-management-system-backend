package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class DogCreateDto {
    @NotBlank
    private String name;
    private LocalDate birthDate;

    @NotBlank
    private String dogCode;

    @NotNull
    private Long dogStatusId;

    private Long coupleId;
    private Long feedingLevelId;
    private String unitCode;
    private String unitName;
    private String birthPlace;
    private String majorCode;
    private String majorName;
    private String caretaker;
}
