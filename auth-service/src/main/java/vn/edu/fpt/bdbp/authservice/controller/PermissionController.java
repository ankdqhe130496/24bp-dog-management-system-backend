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
@RequestMapping(CommonConstants.API_USER_PERMISSION)
@RequiredArgsConstructor
public class PermissionController {

    private final PermissionService permissionService;
    private final UserHistoryService userHistoryService;

    @GetMapping
    @PreAuthorize("hasAuthority('PERMISSION_VIEW')")
    public ResponseEntity<ApiResponse<List<PermissionEntity>>> getAllPermissions(HttpServletRequest request) {
        String username = request.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        userHistoryService.log(username , "PERMISSION_VIEW", "Lấy danh sách quyền", true, MessageConstants.VIEW_PERMISSION_LIST_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(permissionService.getAllPermissions()));
    }

}