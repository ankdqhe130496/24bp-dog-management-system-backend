package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;

@Data
public class UserHistoryLogRequest {

    private String username;
    private String action;
    private String description;
    private Boolean status;
    private String message;

}