package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String username;
    private boolean enabled;
    private RoleDTO role;
}