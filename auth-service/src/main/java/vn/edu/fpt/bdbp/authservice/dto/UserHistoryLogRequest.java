package vn.edu.fpt.bdbp.authservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserHistoryLogRequest {

    @NotBlank(message = "{auth.username.required}")
    @Size(min = 4,max = 50, message = "{auth.username.size}")
    private String username;

    @NotBlank(message = "{history.action.required}")
    @Size(max = 50, message = "{history.action.size}")
    @Pattern(
            regexp = "^[A-Z_]+$",
            message = "{history.action.invalid}"
    )
    private String action;

    @Size(max = 255, message = "{history.description.size}")
    private String description;

    @NotNull(message = "{history.status.required}")
    private Boolean status;

    @Size(max = 500, message = "{history.message.size}")
    private String message;

}