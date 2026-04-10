package vn.edu.fpt.bdbp.authservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
public class RoleRequest {
    @NotBlank(message = "{role.name.required}")
    @Size(min = 3, max = 50, message = "{role.name.size}")
    @Pattern(
            regexp = "^[A-Z0-9_]+$",
            message = "{role.name.invalid}"
    )
    private String name;

    @NotNull(message = "{role.permissionIds.required}")
    @Size(min = 1, message = "{role.permissionIds.size}")
    private Set<@NotNull(message = "{role.permissionId.invalid}") Long> permissionIds;
}