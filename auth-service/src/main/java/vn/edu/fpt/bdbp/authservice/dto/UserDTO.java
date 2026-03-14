package vn.edu.fpt.bdbp.authservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
@Data
public class UserDTO {
    private Long id;
    private String username;
    private String fullName;
    private String phone;
    private boolean enabled;

    @JsonIgnore
    private RoleDTO role;
    
    private UnitDTO unit;
}