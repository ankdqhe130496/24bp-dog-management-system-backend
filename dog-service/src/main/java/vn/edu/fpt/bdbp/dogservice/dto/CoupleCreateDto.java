package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;

import java.time.LocalDate;

@Getter
@Setter
public class CoupleCreateDto {
    @NotBlank
    private String dadDogCode;

    @NotBlank
    private String momDogCode;

    @NotNull
    private LocalDate matingDate;

    @NotNull
    private CoupleStatus status;
}
