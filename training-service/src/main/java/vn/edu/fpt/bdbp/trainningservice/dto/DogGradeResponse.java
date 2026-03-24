package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class DogGradeResponse {
    private Long dogId;
    private String dogCode;
    private String dogName;
    private List<ScoreResponse> score; // hoặc field bạn đang dùng
}
