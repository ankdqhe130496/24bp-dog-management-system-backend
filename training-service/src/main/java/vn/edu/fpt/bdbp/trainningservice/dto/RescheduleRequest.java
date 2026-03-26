package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RescheduleRequest {
    private LocalDateTime newStartTime;
    private LocalDateTime newEndTime;
    private String reason;
}