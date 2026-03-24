package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class SubjectWithDogsResponse {
    private Long subjectId;
    private String subjectName;
    private List<DogGradeResponse> dogs;
}
