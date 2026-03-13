package vn.edu.fpt.bdbp.authservice.controller;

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
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.util.ResponseCode;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;
    private final PermissionService permissionService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleEntity>> createRole(@RequestBody RoleRequest request) {

        RoleEntity role = roleService.createRole(request);

        return ResponseEntity.ok(ApiResponse.success(role));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_VIEW')")
    public ResponseEntity<ApiResponse<List<RoleEntity>>> getAllRoles() {

        return ResponseEntity.ok(ApiResponse.success(roleService.getAllRoles()));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleEntity>> updateRole(
            @PathVariable Long id,
            @RequestBody RoleRequest request
    ) {

        RoleEntity role = roleService.updateRole(id, request);

        return ResponseEntity.ok(ApiResponse.success(role));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<String>> deleteRole(@PathVariable Long id) {

        roleService.deleteRole(id);

        return ResponseEntity.ok(ApiResponse.success("Role deleted successfully"));
    }

    @PutMapping("/{id}/permissions")
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public ResponseEntity<ApiResponse<RoleEntity>> assignPermissions(
            @PathVariable Long id,
            @RequestBody RoleRequest request
    ) {
        RoleEntity role = roleService.findById(id).orElse(null);
        if(role == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(ResponseCode.ERROR,"Role is not exist"));
        }
        Set<PermissionEntity> permissions = permissionService.findByIds(request.getPermissionIds());
        if(permissions.size() == 0){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(ResponseCode.ERROR,"List Permission is empty"));
        }
        role.setPermissions(permissions);
        roleService.save(role);

        return ResponseEntity.ok(ApiResponse.success(role));
    }
}