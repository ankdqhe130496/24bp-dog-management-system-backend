package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class SemesterDTO {
    private Integer id;
    private String semesterCode;
    private String semesterName;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;
    private Boolean isActive;
}
