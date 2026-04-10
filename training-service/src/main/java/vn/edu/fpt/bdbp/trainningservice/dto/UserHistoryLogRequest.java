package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserHistoryLogRequest {
    private String username;
    private String action;
    private String description;
    private Boolean status;
    private String message;
}
