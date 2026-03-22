package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GradeResponse {
    private Long id;
    private Long dogId;
    private String dogCode;
    private String dogName;
    private Long semesterId;
    private String semesterName;
    private Long majorId;
    private String majorName;
    private double average;
    private int status;
}