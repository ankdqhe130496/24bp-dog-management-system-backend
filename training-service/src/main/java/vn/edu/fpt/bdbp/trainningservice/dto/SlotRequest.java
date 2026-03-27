package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SlotRequest {
    private String title;
    private int duration;
    private int slotOrder;
    private Long weekId;
}