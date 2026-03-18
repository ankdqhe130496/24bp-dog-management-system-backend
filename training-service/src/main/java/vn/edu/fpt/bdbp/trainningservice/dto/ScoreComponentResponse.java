package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ScoreComponentResponse {
    private Long id;
    private String name;
}