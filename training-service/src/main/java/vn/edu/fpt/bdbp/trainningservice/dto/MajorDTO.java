package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MajorDTO {
    private Integer id;
    private String majorCode;
    private String majorName;
    private String description;
}