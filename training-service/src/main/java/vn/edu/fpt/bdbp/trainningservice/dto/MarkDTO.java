package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MarkDTO {
    private Integer id;
    private Integer scoreItemId;
    private Double score;
    private String note;
}