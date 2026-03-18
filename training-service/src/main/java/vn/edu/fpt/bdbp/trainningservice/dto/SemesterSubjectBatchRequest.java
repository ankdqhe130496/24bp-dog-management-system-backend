package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class SemesterSubjectBatchRequest {
    private Long semesterId;
    private List<SemesterSubjectItemRequest> items;
}