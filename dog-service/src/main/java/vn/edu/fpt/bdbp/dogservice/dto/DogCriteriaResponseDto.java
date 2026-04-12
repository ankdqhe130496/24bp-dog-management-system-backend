package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DogCriteriaResponseDto {
    private Long id;
    private Long criteriaId;
    private String criteriaName;
    /** Điểm tối đa theo tiêu chí (để FE hiển thị). */
    private Integer criteriaMaxScore;
    private Integer scoreScale;
    private String dogCode;
}
