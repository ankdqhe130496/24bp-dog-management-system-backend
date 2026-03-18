package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ComponentWeightResponse {
    private Long id;
    private Long semesterId;
    private Long componentId;
    private Double weight;
}