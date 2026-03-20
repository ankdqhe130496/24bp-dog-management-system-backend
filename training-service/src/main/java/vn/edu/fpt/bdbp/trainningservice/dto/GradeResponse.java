package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GradeResponse {
    private Long id;
    private Long dogId;
    private Long semesterId;
    private Long majorId;
    private List<GradeDetailResponse> details;
}