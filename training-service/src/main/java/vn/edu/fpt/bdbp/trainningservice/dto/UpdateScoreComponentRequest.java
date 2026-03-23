package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

@Data
public class UpdateScoreComponentRequest {

    private Long id;
    private String name;
    private Double weight;
    private Double maxScore;
    private Boolean required;
}