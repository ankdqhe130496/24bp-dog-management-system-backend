package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SyllabusSubjectResponse {
    private Long id;
    private String title;
    private Double version;
    private Boolean active;

}
