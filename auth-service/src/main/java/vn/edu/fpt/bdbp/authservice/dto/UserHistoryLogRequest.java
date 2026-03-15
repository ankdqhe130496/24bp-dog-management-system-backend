package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 15/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 15/03/2026
 *
 *
 */
@Data
public class UserHistoryLogRequest {

    private String username;
    private String action;
    private String description;
    private Boolean status;
    private String message;

}