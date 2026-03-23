package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GradeDetailResponse {
    private Long subjectId;
    private String subjectName;
    private Long syllabusId;
    private Double averageScore;
    private int weight;
    private List<ScoreResponse> scores;
}