package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

import java.time.LocalTime;

@Data
public class SeasonBreakRequest {

    private String name;

    private LocalTime startTime;
    private LocalTime endTime;
}