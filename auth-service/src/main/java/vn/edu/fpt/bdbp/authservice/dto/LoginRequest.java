package vn.edu.fpt.bdbp.authservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequest {
    @NotBlank(message = "{auth.username.required}")
    private String username;

    @NotBlank(message = "{auth.password.required}")
    private String password;
}