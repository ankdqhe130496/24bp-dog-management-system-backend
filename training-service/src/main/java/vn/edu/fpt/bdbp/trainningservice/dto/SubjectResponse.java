package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SubjectResponse {
    private Long id;
    private String name;
    private String description;
    private boolean active;
    private int weight;
    private List<SyllabusSubjectResponse> syllabuses;
}