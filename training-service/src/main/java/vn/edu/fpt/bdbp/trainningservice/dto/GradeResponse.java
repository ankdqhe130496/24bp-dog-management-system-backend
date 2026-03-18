package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GradeResponse {
    private Long id;
    private String dogCode;
    private Long semesterId;
    private List<GradeDetailResponse> details;
}