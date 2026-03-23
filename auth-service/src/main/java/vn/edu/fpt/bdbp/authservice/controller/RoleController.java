package vn.edu.fpt.bdbp.authservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.authservice.dto.RoleRequest;
import vn.edu.fpt.bdbp.authservice.dto.RoleResponse;
import vn.edu.fpt.bdbp.authservice.entity.PermissionEntity;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.service.PermissionService;
import vn.edu.fpt.bdbp.authservice.service.RoleService;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;
import vn.edu.fpt.bdbp.authservice.util.RoleMapper;
import vn.edu.fpt.bdbp.authservice.util.UserMapper;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.util.ResponseCode;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping(CommonConstants.API_USER_ROLE)
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;
    private final UserHistoryService userHistoryService;
    private String getUsername(HttpServletRequest request) {
        return request.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleResponse>> createRole(
            @RequestBody RoleRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = getUsername(httpRequest);
        userHistoryService.log(username, "ROLE_MANAGE", "Tạo chức vụ", true, MessageConstants.CREATE_ROLE_SUCCESS);
        RoleResponse role = RoleMapper.toDTO(roleService.createRole(request));
        return ResponseEntity.ok(ApiResponse.success(role));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_VIEW')")
    public ResponseEntity<ApiResponse<List<RoleResponse>>> getAllRoles(HttpServletRequest request) {
        String username = getUsername(request);
        userHistoryService.log(username, "ROLE_VIEW", "Xem danh sách role", true, MessageConstants.VIEW_ROLE_LIST_SUCCESS);
        List<RoleResponse> roles = roleService.getAllRoles().stream()
                .map(RoleMapper::toDTO)
                .toList();
        return ResponseEntity.ok(ApiResponse.success(roles));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleResponse>> updateRole(
            @PathVariable Long id,
            @RequestBody RoleRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = getUsername(httpRequest);
        RoleResponse role = RoleMapper.toDTO(roleService.updateRole(id, request));
        userHistoryService.log(username, "ROLE_MANAGE", "Cập nhật chức vụ", true, MessageConstants.UPDATE_ROLE_SUCCESS);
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
        userHistoryService.log(username, "ROLE_MANAGE", "Xóa chức vụ", true, "SUCCESS");
        return ResponseEntity.ok(ApiResponse.success(MessageConstants.DELETE_ROLE_SUCCESS));
    }

    @PutMapping("/{id}/permissions")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleResponse>> assignPermissions(
            @PathVariable Long id,
            @RequestBody RoleRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = getUsername(httpRequest);
        userHistoryService.log(username, "ROLE_MANAGE", "Phân quyền", true, "SUCCESS");
        RoleResponse role = RoleMapper.toDTO(roleService.assignPermissions(id, request.getPermissionIds()));
        return ResponseEntity.ok(ApiResponse.success(role));
    }
}