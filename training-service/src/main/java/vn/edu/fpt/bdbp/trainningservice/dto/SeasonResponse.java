package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalTime;
import java.util.List;

@Builder
@Data
public class SeasonResponse {

    private Long id;
    private String name;

    private LocalTime startTime;
    private LocalTime endTime;

    private int slotDuration;
    private int breakBetweenSlots;

    private List<SeasonBreakResponse> breaks;
}