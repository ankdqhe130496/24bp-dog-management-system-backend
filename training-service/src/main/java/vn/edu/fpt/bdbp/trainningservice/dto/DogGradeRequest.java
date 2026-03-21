package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;
import lombok.Getter;

@Data
@Getter
public class DogGradeRequest {
    private Long dogId;
    private String dogCode;
    private String dogName;

}
