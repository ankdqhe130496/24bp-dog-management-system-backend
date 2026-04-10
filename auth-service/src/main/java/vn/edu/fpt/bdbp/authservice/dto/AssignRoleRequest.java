package vn.edu.fpt.bdbp.authservice.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AssignRoleRequest {
    @NotNull(message = "{user.roleId.required}")
    @Min(value = 1, message = "{user.roleId.invalid}")
    private Long roleId;
}
