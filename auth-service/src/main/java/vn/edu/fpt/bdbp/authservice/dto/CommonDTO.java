package vn.edu.fpt.bdbp.authservice.dto;

public class CommonDTO {
    public record ChangePasswordDTO(
            String newPassword
    ) {}

    public record SelfChangePasswordDTO(
            String oldPassword,
            String newPassword
    ) {}
}
