package vn.edu.fpt.bdbp.authservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.edu.fpt.bdbp.authservice.dto.PermissionResponse;
import vn.edu.fpt.bdbp.authservice.service.PermissionService;
import vn.edu.fpt.bdbp.authservice.util.PermissionMapper;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_USER_PERMISSION)
@RequiredArgsConstructor
public class PermissionController {

    private final PermissionService permissionService;

    @GetMapping
    @PreAuthorize("hasAuthority('PERMISSION_VIEW')")
    public ResponseEntity<ApiResponse<List<PermissionResponse>>> getAllPermissions(
    ) {
        List<PermissionResponse> permissionResponseList = permissionService.getAllPermissions()
                .stream()
                .map(PermissionMapper::toDTO)
                .toList();
        return ResponseEntity.ok(ApiResponse.success(permissionResponseList));
    }
}