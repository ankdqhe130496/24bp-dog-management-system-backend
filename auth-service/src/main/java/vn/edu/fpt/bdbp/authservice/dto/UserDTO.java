package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;

@Data
public class UserDTO {

    private Long id;
    private String username;
    private String fullName;
    private String phone;
    private boolean enabled;
    private RoleDTO role;

}