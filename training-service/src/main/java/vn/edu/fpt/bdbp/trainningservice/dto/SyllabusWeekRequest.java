package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class SyllabusWeekRequest {
    private Integer weekNumber;
    private String topic;
    private String content;
    private List<SlotRequest> slots;
}