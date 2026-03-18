package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GradeDetailResponse {
    private Long subjectId;
    private String subjectName;
    private Double averageScore;
    private List<ScoreResponse> scores;
}