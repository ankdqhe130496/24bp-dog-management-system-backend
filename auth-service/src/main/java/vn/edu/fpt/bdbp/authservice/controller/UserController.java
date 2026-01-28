package vn.edu.fpt.bdbp.authservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.authservice.dto.UserDTO;
import vn.edu.fpt.bdbp.authservice.service.UserService;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;
import vn.edu.fpt.bdbp.authservice.repository.UserRepository;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('USER_VIEW')")
    public ResponseEntity<ApiResponse<List<UserDTO>>> getAllUsers() {
        return ResponseEntity.ok(ApiResponse.success(userService.getAllUsers()));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or #id == principal.id")
    public ResponseEntity<ApiResponse<UserDTO>> updateUser(
            @PathVariable Long id,
            @RequestBody UserDTO dto
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(userService.updateUser(id, dto))
        );
    }

    public record ChangePasswordDTO(
            String newPassword
    ) {}

    @PutMapping("/{id}/password")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> changeUserPassword(
            @PathVariable Long id,
            @RequestBody ChangePasswordDTO dto
    ) {
        userService.changePassword(id, dto.newPassword());
        return ResponseEntity.ok(ApiResponse.success("Password updated", null));
    }

    public record AssignRoleDTO(
            List<String> roles,
            List<String> permissions
    ) {}

    @PutMapping("/{id}/roles")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> assignRoles(
            @PathVariable Long id,
            @RequestBody AssignRoleDTO dto
    ) {
        userService.assignRoles(id, dto.roles(), dto.permissions());
        return ResponseEntity.ok(ApiResponse.success("Roles updated", null));
    }

    public record UserStatusDTO(
            boolean enabled
    ) {}

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> changeUserStatus(
            @PathVariable Long id,
            @RequestBody UserStatusDTO dto
    ) {
        userService.changeStatus(id, dto.enabled());
        return ResponseEntity.ok(
                ApiResponse.success(dto.enabled() ? "User enabled" : "User disabled", null)
        );
    }

}
