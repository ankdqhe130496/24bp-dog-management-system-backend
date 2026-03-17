package vn.edu.fpt.bdbp.authservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.authservice.dto.RoleRequest;
import vn.edu.fpt.bdbp.authservice.entity.PermissionEntity;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.service.PermissionService;
import vn.edu.fpt.bdbp.authservice.service.RoleService;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;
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
    private final PermissionService permissionService;
    private final UserHistoryService userHistoryService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleEntity>> createRole(@RequestBody RoleRequest request, HttpServletRequest httpRequest) {
        RoleEntity role = roleService.createRole(request);
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        if(role == null){
            userHistoryService.log(username , "ROLE_MANAGE", "Tạo chức vụ", false, MessageConstants.CREATE_ROLE_FAIL);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(ResponseCode.ERROR, MessageConstants.CREATE_ROLE_FAIL));
        }
        userHistoryService.log(username , "ROLE_MANAGE", "Tạo chức vụ", true, MessageConstants.CREATE_ROLE_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(role));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_VIEW')")
    public ResponseEntity<ApiResponse<List<RoleEntity>>> getAllRoles(HttpServletRequest httpRequest) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        userHistoryService.log(username , "ROLE_MANAGE", "Xem danh sách", true, MessageConstants.VIEW_ROLE_LIST_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(roleService.getAllRoles()));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleEntity>> updateRole(
            @PathVariable Long id,
            @RequestBody RoleRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        if(!roleService.isRoleExised(id)){
            userHistoryService.log(username , "ROLE_MANAGE", "Cập nhật chức vụ", false, MessageConstants.ROLE_NOT_EXISTED);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(ResponseCode.ERROR, MessageConstants.ROLE_NOT_EXISTED));
        }
        RoleEntity role = roleService.updateRole(id, request);
        userHistoryService.log(username , "ROLE_MANAGE", "Cập nhật chức vụ", true, MessageConstants.UPDATE_ROLE_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(role));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<String>> deleteRole(@PathVariable Long id, HttpServletRequest httpRequest) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        roleService.deleteRole(id);
        userHistoryService.log(username , "ROLE_MANAGE", "Xóa chức vụ", true, MessageConstants.DELETE_ROLE_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(MessageConstants.DELETE_ROLE_SUCCESS));
    }

    @PutMapping("/{id}/permissions")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleEntity>> assignPermissions(
            @PathVariable Long id,
            @RequestBody RoleRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        RoleEntity role = roleService.findById(id).orElse(null);
        if(role == null){
            userHistoryService.log(username , "ROLE_MANAGE", "Phân quyền", false, MessageConstants.ROLE_NOT_EXISTED);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(ResponseCode.ERROR,MessageConstants.ROLE_NOT_EXISTED));
        }
        Set<PermissionEntity> permissions = permissionService.findByIds(request.getPermissionIds());
        role.setPermissions(permissions);
        roleService.save(role);
        userHistoryService.log(username , "ROLE_MANAGE", "Phân quyền", true, MessageConstants.ASSIGN_PERMISSION_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(role));
    }
}