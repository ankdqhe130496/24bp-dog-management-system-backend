package vn.edu.fpt.bdbp.authservice.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "{auth.username.required}")
    @Size(min = 4, max = 30, message = "{auth.username.size}")
    @Pattern(
            regexp = "^[a-zA-Z0-9](?:[a-zA-Z0-9._-]{2,28}[a-zA-Z0-9])?$",
            message = "{auth.username.invalid}"
    )
    private String username;

    @NotBlank(message = "{auth.password.required}")
    @Size(min = 8, max = 100, message = "{auth.password.size}")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).*$",
            message = "{auth.password.invalid}"
    )
    private String password;

    @NotNull(message = "{user.roleId.required}")
    @Min(value = 1, message = "{user.roleId.invalid}")
    private Long roleId;

    @NotNull(message = "{user.unitId.required}")
    @Min(value = 1, message = "{user.unitId.invalid}")
    private Long unitId;
}