package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

@Data
public class SemesterSubjectItemRequest {
    private Long subjectId;
    private Long majorId; // null nếu là môn chung
}