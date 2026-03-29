package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SyllabusWeekResponse {

    private Long id;
    private Integer weekNumber;
    private String topic;
    private String content;
    private List<SlotResponse> slots;
}