package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class CreateScoreComponentsRequest {

    private Long courseId;
    private List<ScoreComponentRequest> components;
}