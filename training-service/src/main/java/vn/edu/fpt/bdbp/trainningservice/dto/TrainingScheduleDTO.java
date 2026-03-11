package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

@Data
public class TrainingScheduleDTO {
    private String scheduleName;
    private String examDate;
    private String location;
    private Long termSubjectId;
    private String status;
}
