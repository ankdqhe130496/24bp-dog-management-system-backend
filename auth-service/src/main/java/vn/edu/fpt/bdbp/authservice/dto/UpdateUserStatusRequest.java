package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;

@Data
public class UpdateUserStatusRequest {
    private boolean enabled;
}
