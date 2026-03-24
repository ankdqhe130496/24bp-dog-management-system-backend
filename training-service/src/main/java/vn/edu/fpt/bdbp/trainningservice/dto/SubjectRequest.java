package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

@Data
public class SubjectRequest {
    private Long id;
    private int weight;
    private String name;
    private String description;
    private Long syllabusId;
}