package vn.edu.fpt.bdbp.authservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.authservice.dto.PermissionResponse;
import vn.edu.fpt.bdbp.authservice.entity.PermissionEntity;
import vn.edu.fpt.bdbp.authservice.service.PermissionService;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;
import vn.edu.fpt.bdbp.authservice.util.PermissionMapper;
import vn.edu.fpt.bdbp.authservice.util.RoleMapper;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_USER_PERMISSION)
@RequiredArgsConstructor
public class PermissionController {

    private final PermissionService permissionService;
    private final UserHistoryService userHistoryService;

    private String getUsername(HttpServletRequest request) {
        return request.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('PERMISSION_VIEW')")
    public ResponseEntity<ApiResponse<List<PermissionResponse>>> getAllPermissions(
            HttpServletRequest request
    ) {
        String username = getUsername(request);
        List<PermissionResponse> permissionResponseList = permissionService.getAllPermissions()
                .stream()
                .map(PermissionMapper::toDTO)
                .toList();
        userHistoryService.log(username,"PERMISSION_VIEW","Lấy danh sách quyền",true, MessageConstants.VIEW_PERMISSION_LIST_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(permissionResponseList));
    }
}