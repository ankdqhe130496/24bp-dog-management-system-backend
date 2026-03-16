package vn.edu.fpt.bdbp.authservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

@Data
public class UpdateUserRequest {
    private String fullName;
    private String phone;
    private boolean enabled;
    private Long unitId;
    private Long roleId;

}
