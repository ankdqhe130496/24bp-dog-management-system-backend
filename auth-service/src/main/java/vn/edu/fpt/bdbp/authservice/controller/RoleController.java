package vn.edu.fpt.bdbp.authservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.authservice.dto.RoleDetailResponse;
import vn.edu.fpt.bdbp.authservice.dto.RoleRequest;
import vn.edu.fpt.bdbp.authservice.dto.RoleResponse;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.service.RoleService;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.util.AuthServiceUtil;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;
import vn.edu.fpt.bdbp.authservice.util.RoleMapper;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_USER_ROLE)
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;
    private final UserHistoryService userHistoryService;
    private final MessageUtil messageUtil;
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleDetailResponse>> GetPermissionbyId(
            @PathVariable Long id,

            HttpServletRequest httpRequest
    ) {
        String username = AuthServiceUtil.getUsername(httpRequest);
        userHistoryService.log(username, "ROLE_MANAGE", messageUtil.getMessage(MessageConstants.ROLE_ASSIGN_PERMISSION_ACTION), true, messageUtil.getMessage(MessageConstants.ROLE_ASSIGN_PERMISSION_SUCCESS));
        RoleEntity role = roleService.getById(id);
        return ResponseEntity.ok(ApiResponse.success(RoleMapper.toRoleDetailResponse(role)));
    }
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleResponse>> createRole(
            @Valid @RequestBody RoleRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = AuthServiceUtil.getUsername(httpRequest);
        userHistoryService.log(username, "ROLE_MANAGE", "Tạo chức vụ", true, messageUtil.getMessage(MessageConstants.ROLE_CREATE_SUCCESS));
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
        String username = AuthServiceUtil.getUsername(httpRequest);
        RoleResponse role = RoleMapper.toDTO(roleService.updateRole(id, request));
        userHistoryService.log(username, "ROLE_MANAGE", messageUtil.getMessage(MessageConstants.ROLE_UPDATE_ACTION), true, messageUtil.getMessage(MessageConstants.ROLE_UPDATE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(role));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<String>> deleteRole(
            @PathVariable Long id,
            HttpServletRequest httpRequest
    ) {
        String username = AuthServiceUtil.getUsername(httpRequest);
        roleService.deleteRole( id);
        userHistoryService.log(username, "ROLE_MANAGE", messageUtil.getMessage(MessageConstants.ROLE_DELETE_ACTION), true, messageUtil.getMessage(MessageConstants.ROLE_DELETE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.ROLE_DELETE_SUCCESS)));
    }

    @PutMapping("/{id}/permissions")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleResponse>> assignPermissions(
            @PathVariable Long id,
            @Valid @RequestBody RoleRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = AuthServiceUtil.getUsername(httpRequest);
        userHistoryService.log(username, "ROLE_MANAGE", messageUtil.getMessage(MessageConstants.ROLE_ASSIGN_PERMISSION_ACTION), true, messageUtil.getMessage(MessageConstants.ROLE_ASSIGN_PERMISSION_SUCCESS));
        RoleResponse role = RoleMapper.toDTO(roleService.assignPermissions(id, request.getPermissionIds()));
        return ResponseEntity.ok(ApiResponse.success(role));
    }
}