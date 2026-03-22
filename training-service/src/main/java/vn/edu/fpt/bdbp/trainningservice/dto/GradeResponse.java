package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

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
    private String createBy;
    private LocalDateTime createAt;
    private String confirmBy;
    private LocalDateTime confirmAt;
    private String approveBy;
    private LocalDateTime approveAt;
}