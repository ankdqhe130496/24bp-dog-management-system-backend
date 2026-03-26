package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

import java.time.LocalTime;
import java.util.List;

@Data
public class SeasonRequest {

    private String name;

    private LocalTime startTime;
    private LocalTime endTime;

    private int slotDuration;
    private int breakBetweenSlots;

    private List<SeasonBreakRequest> breaks;
}