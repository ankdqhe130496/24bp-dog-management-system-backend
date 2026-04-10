package vn.edu.fpt.bdbp.authservice.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UpdateUserRequest {
    @NotBlank(message = "{user.fullName.required}")
    @Size(max = 100, message = "{user.fullName.size}")
    private String fullName;

    @NotBlank(message = "{user.phone.required}")
    @Pattern(
            regexp = "^(0|\\+84)[0-9]{9}$",
            message = "{user.phone.invalid}"
    )
    private String phone;

    private boolean enabled;

    @NotNull(message = "{user.unitId.required}")
    @Min(value = 1, message = "{user.unitId.invalid}")
    private Long unitId;

    @NotNull(message = "{user.roleId.required}")
    @Min(value = 1, message = "{user.roleId.invalid}")
    private Long roleId;
}
