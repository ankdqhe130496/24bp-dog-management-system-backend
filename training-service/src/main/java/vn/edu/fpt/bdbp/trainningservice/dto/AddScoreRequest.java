package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;
/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
@Data
public class AddScoreRequest {
    private Long subjectId;
    private Long componentId;
    private Double value;
}