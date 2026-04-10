package vn.edu.fpt.bdbp.authservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {
    @NotBlank(message = "{auth.username.required}")
    private String username;

    @NotBlank(message = "{auth.password.required}")
    private String password;
}