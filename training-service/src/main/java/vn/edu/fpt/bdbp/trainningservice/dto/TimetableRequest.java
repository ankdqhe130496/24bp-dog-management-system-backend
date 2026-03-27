package vn.edu.fpt.bdbp.trainningservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class TimetableRequest {

    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private int slotIndex;

    private String subjectName;
    private String teacher;
    private String location;
    private String note;

    private Long syllabusSlotId;
}