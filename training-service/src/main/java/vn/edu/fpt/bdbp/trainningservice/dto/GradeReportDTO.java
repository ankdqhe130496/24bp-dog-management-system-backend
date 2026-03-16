package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GradeReportDTO {
    private Integer id;
    private String dogCode;
    private Integer termSubjectId;
    private Double finalScore;
}