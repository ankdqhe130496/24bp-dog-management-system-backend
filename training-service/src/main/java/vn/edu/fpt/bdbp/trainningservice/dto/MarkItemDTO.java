package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class MarkItemDTO {
    private Integer id;
    private Integer gradeReportId;
    private Integer markTypeId;
    private Integer weight;
}
