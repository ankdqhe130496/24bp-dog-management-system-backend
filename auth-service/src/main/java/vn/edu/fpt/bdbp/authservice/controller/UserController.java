package vn.edu.fpt.bdbp.authservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.authservice.dto.AssignRoleRequest;
import vn.edu.fpt.bdbp.authservice.dto.DashboardResponse;
import vn.edu.fpt.bdbp.authservice.dto.UpdateUserRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserResponse;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.service.UserService;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import lombok.RequiredArgsConstructor;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 11/03/2026
 *
 *
 */
@RestController
@RequestMapping(CommonConstants.API_USER)
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserHistoryService userHistoryService;

    private String getUsername(HttpServletRequest request) {
        return request.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('USER_VIEW')")
    public ResponseEntity<ApiResponse<Page<UserResponse>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            HttpServletRequest request
    ) {
        String username = getUsername(request);
        userHistoryService.log(username, "USER_VIEW", "Xem danh sách user", true, MessageConstants.VIEW_USER_LIST_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(userService.getAllUsers(page, size)));
    }

    @GetMapping("/stats")
    @PreAuthorize("hasAuthority('USER_VIEW')")
    public ApiResponse<DashboardResponse> getDashboardStats(HttpServletRequest request) {
        String username = getUsername(request);
        userHistoryService.log(username, "USER_VIEW", "Xem dashboard", true, "SUCCESS");
        return ApiResponse.success(userService.getDashboard());
    }

    @PutMapping("/{id}/assign")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> assignRole(
            @PathVariable Long id,
            @RequestBody AssignRoleRequest req,
            HttpServletRequest request
    ) {
        String username = getUsername(request);
        userService.assignRole(id, req.getRoleId());
        userHistoryService.log(username, "USER_UPDATE", "Phân quyền", true, MessageConstants.ASSIGN_ROLE_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(MessageConstants.ASSIGN_ROLE_SUCCESS));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable Long id,
            @RequestBody UpdateUserRequest req,
            HttpServletRequest request
    ) {
        String username = getUsername(request);
        UserResponse user = userService.updateUser(id, req);
        userHistoryService.log(username, "USER_UPDATE", "Cập nhật user", true, MessageConstants.UPDATE_USER_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(user));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> updateUserStatus(
            @PathVariable Long id,
            @RequestBody UpdateUserRequest req,
            HttpServletRequest request
    ) {
        String username = getUsername(request);
        userService.updateStatus(id, req.isEnabled());
        userHistoryService.log(username,"USER_UPDATE", req.isEnabled() ? "Kích hoạt user" : "Vô hiệu user",true,MessageConstants.UPDATE_USER_STATUS_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(MessageConstants.UPDATE_USER_STATUS_SUCCESS));
    }
}