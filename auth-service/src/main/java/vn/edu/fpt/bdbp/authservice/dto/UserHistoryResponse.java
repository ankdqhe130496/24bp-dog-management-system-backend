package vn.edu.fpt.bdbp.authservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserHistoryResponse {

    private Long id;
    private String username;
    private String action;
    private String description;
    private Boolean status;
    private String message;
    private LocalDateTime createdAt;

}