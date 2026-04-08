package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;

@Data
public class UpdateUserRequest {
    private String fullName;
    private String phone;
    private boolean enabled;
    private Long unitId;
    private Long roleId;

}
