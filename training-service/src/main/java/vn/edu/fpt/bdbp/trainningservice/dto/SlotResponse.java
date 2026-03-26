package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SlotResponse {
    private Long id;
    private String title;

    private int status;
    private String statusName;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private boolean rescheduled;
}