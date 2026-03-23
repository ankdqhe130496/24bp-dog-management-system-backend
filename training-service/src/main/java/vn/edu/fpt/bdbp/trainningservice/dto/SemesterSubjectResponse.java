package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SemesterSubjectResponse {
    private Long id;
    private Long semesterId;
    private Long subjectId;
    private String subjectName;
    private Long syllabusId;
    private String syllabusName;
    private int subjectWeight;
}