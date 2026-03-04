package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class TermSubjectDTO {
    private Integer id;
    private Integer subjectId;
    private Integer termCode;
    private Integer weight;
}
