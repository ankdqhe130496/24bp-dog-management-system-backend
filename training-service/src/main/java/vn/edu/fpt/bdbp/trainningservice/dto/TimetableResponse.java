package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Builder
@Data
public class TimetableResponse {

    private Long id;

    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private int slotIndex;

    private String subjectName;
    private String teacher;
    private String location;
    private String note;

    private Long semesterId;
    private Long syllabusSlotId;

    //13/4/2026 update by Hoc
    private List<Long> classIds;
    private List<String> classNames;
}