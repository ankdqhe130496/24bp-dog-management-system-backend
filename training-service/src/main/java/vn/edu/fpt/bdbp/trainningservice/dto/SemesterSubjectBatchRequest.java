package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class SemesterSubjectBatchRequest {
    private Long majorId;
    private List<SemesterSubjectItemRequest> items;
}