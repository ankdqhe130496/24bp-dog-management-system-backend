package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
    private String role_id;
}