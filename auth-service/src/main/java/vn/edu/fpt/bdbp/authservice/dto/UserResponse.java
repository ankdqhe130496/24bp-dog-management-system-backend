package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserResponse {
    private Long id;
    private String username;
    private String fullName;
    private String phone;
    private boolean enabled;
    private RoleDTOIgnorePermisson role;
    private UnitDTO unit;
}