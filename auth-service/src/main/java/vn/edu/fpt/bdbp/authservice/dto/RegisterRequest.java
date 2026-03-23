package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
@Data
public class RegisterRequest {
    private String username;
    private String password;
    private long roleId;
    private long unitId;
}