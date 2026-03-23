package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

@Data
public class SyllabusWeekRequest {
    private Integer weekNumber;
    private String topic;
    private String content;
}