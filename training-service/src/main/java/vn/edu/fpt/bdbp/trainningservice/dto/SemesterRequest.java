package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class SemesterRequest {
    @NotBlank(message = "{semester.name.required}")
    private String name;

    @NotNull(message = "{semester.startDate.required}")
    @FutureOrPresent(message = "{semester.startDate.futureOrPresent}")
    private LocalDate startDate;

    @NotNull(message = "{semester.endDate.required}")
    @Future(message = "{semester.endDate.future}")
    private LocalDate endDate;

    @AssertTrue(message = "{semester.date.invalid}")
    public boolean isValidDateRange() {
        if (startDate == null || endDate == null) return true;
        return endDate.isAfter(startDate);
    }
}