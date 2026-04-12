package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClassRequest {

    @NotBlank(message = "{class.code.required}")
    @Size(min = 3, max = 50, message = "{class.code.length}")
    private String classCode;

    @NotBlank(message = "{class.name.required}")
    @Size(max = 100, message = "{class.name.length}")
    private String name;

    @NotNull(message = "{class.semester.required}")
    private Long semesterId;

    private Long majorId;

    @Min(value = 1, message = "{class.maxStudents.min}")
    @Max(value = 300, message = "{class.maxStudents.max}")
    private Integer maxStudents = 50;

    @Size(max = 100, message = "{class.teacherName.length}")
    private String teacherName;

    @FutureOrPresent(message = "{class.startDate.invalid}")
    private LocalDateTime startDate;

    @Future(message = "{class.endDate.invalid}")
    private LocalDateTime endDate;

    @AssertTrue(message = "{class.endDate.afterStart}")
    private boolean isEndDateAfterStartDate() {
        if (startDate == null || endDate == null) {
            return true; // Sẽ được kiểm tra bởi @NotNull / @Future
        }
        return endDate.isAfter(startDate);
    }
}