package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
@Data
@AllArgsConstructor
public class UserHistoryLogRequest {
    private String username;
    private String action;
    private String description;
    private boolean success;
    private String message;
}
