package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubjectDTO {
    private Integer id;
    private String subjectCode;
    private String subjectName;
    private Boolean isRequired;
    private String majorCode;
    private String description;
    private Boolean isActive;
    private String majorName;
}
