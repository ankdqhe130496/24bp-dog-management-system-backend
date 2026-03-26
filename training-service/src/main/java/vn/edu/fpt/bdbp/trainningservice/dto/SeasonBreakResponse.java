package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalTime;

@Builder
@Data
public class SeasonBreakResponse {

    private Long id;
    private String name;

    private LocalTime startTime;
    private LocalTime endTime;
}