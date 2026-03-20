package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class CreateGradeBatchRequest {
    private List<Long> dogIds;   // list chó
    private Long majorId;
    private Long semesterId;
}