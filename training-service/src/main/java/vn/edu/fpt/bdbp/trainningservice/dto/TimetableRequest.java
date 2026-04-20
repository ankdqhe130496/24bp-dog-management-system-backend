package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class TimetableRequest {

    private Long classId;

    @NotNull(message = "{timetable.date.required}")
    private LocalDate date;

    @NotNull(message = "{timetable.startTime.required}")
    private LocalTime startTime;

    @NotNull(message = "{timetable.endTime.required}")
    private LocalTime endTime;

    @Min(value = 1, message = "{timetable.slotIndex.min}")
    private int slotIndex;

    @NotBlank(message = "{timetable.subjectName.required}")
    private String subjectName;

    @NotBlank(message = "{timetable.teacher.required}")
    private String teacher;

    @NotBlank(message = "{timetable.location.required}")
    private String location;

    private String note;

    @NotNull(message = "{timetable.syllabusSlotId.required}")
    private Long syllabusSlotId;

    @AssertTrue(message = "{timetable.time.invalid}")
    public boolean isValidTimeRange() {
        if (startTime == null || endTime == null) return true;
        return endTime.isAfter(startTime);
    }
}