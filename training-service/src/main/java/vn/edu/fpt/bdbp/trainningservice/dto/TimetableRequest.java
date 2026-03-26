package vn.edu.fpt.bdbp.trainningservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TimetableRequest {

    private Long semesterId;
    private Long seasonId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
}