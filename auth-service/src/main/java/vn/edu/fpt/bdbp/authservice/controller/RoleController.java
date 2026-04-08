package vn.edu.fpt.bdbp.authservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.authservice.dto.RoleRequest;
import vn.edu.fpt.bdbp.authservice.dto.RoleResponse;
import vn.edu.fpt.bdbp.authservice.service.RoleService;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.util.RoleMapper;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;
import vn.edu.fpt.bdbp.common.constants.MessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_USER_ROLE)
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;
    private final UserHistoryService userHistoryService;
    private final MessageSource messageSource;

    private String getMessage(String code, Object... args) {
        return messageSource.getMessage(code, args, LocaleContextHolder.getLocale());
    }

    private String getUsername(HttpServletRequest request) {
        return request.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleResponse>> createRole(
            @Valid @RequestBody RoleRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = getUsername(httpRequest);
        userHistoryService.log(username, "ROLE_MANAGE", "Tạo chức vụ", true, getMessage(MessageConstants.ROLE_CREATE_SUCCESS));
        RoleResponse role = RoleMapper.toDTO(roleService.createRole(request));
        return ResponseEntity.ok(ApiResponse.success(role));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_VIEW')")
    public ResponseEntity<ApiResponse<List<RoleResponse>>> getAllRoles() {
        List<RoleResponse> roles = roleService.getAllRoles().stream()
                .map(RoleMapper::toDTO)
                .toList();
        return ResponseEntity.ok(ApiResponse.success(roles));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleResponse>> updateRole(
            @PathVariable Long id,
            @Valid @RequestBody RoleRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = getUsername(httpRequest);
        RoleResponse role = RoleMapper.toDTO(roleService.updateRole(id, request));
        userHistoryService.log(username, "ROLE_MANAGE", getMessage(MessageConstants.ROLE_UPDATE_ACTION), true, getMessage(MessageConstants.ROLE_UPDATE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(role));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<String>> deleteRole(
            @PathVariable Long id,
            HttpServletRequest httpRequest
    ) {
        String username = getUsername(httpRequest);
        roleService.deleteRole( id);
        userHistoryService.log(username, "ROLE_MANAGE", getMessage(MessageConstants.ROLE_DELETE_ACTION), true, getMessage(MessageConstants.ROLE_DELETE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(getMessage(MessageConstants.ROLE_DELETE_SUCCESS)));
    }

    @PutMapping("/{id}/permissions")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleResponse>> assignPermissions(
            @PathVariable Long id,
            @Valid @RequestBody RoleRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = getUsername(httpRequest);
        userHistoryService.log(username, "ROLE_MANAGE", getMessage(MessageConstants.ROLE_ASSIGN_PERMISSION_ACTION), true, getMessage(MessageConstants.ROLE_ASSIGN_PERMISSION_SUCCESS));
        RoleResponse role = RoleMapper.toDTO(roleService.assignPermissions(id, request.getPermissionIds()));
        return ResponseEntity.ok(ApiResponse.success(role));
    }
}