package vn.edu.fpt.bdbp.authservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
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
import vn.edu.fpt.bdbp.authservice.util.AuthServiceUtil;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;

import vn.edu.fpt.bdbp.common.dto.ApiResponse;

@RestController
@RequestMapping(ApiConstants.API_USER)
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserHistoryService userHistoryService;
    private final MessageUtil messageUtil;

    @GetMapping
    @PreAuthorize("hasAuthority('USER_VIEW')")
    public ResponseEntity<ApiResponse<Page<UserResponse>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(ApiResponse.success(userService.getAllUsers(page, size)));
    }

    @GetMapping("/stats")
    @PreAuthorize("hasAuthority('USER_VIEW')")
    public ApiResponse<DashboardResponse> getDashboardStats() {
        return ApiResponse.success(userService.getDashboard());
    }

    @PutMapping("/{id}/assign")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> assignRole(
            @PathVariable Long id,
            @Valid @RequestBody AssignRoleRequest req,
            HttpServletRequest httpRequest
    ) {
        String username = AuthServiceUtil.getUsername(httpRequest);
        userService.assignRole(id, req.getRoleId());
        userHistoryService.log(username, "USER_UPDATE", messageUtil.getMessage(MessageConstants.USER_ASSIGN_ROLE_ACTION), true,messageUtil.getMessage(MessageConstants.USER_ASSIGN_ROLE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.USER_ASSIGN_ROLE_SUCCESS)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest req,
            HttpServletRequest httpRequest
    ) {
        String username = AuthServiceUtil.getUsername(httpRequest);
        UserResponse user = userService.updateUser(id, req);
        userHistoryService.log(username, "USER_UPDATE", messageUtil.getMessage(MessageConstants.USER_UPDATE_ACTION), true, messageUtil.getMessage(MessageConstants.USER_UPDATE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(user));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> updateUserStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest req,
            HttpServletRequest httpRequest
    ) {
        String username = AuthServiceUtil.getUsername(httpRequest);
        userService.updateStatus(id, req.isEnabled());
        userHistoryService.log(username,"USER_UPDATE",
                messageUtil.getMessage(req.isEnabled() ? MessageConstants.USER_ACTIVE_ACTION : MessageConstants.USER_DEACTIVE_ACTION) ,
                true,
                messageUtil.getMessage(req.isEnabled() ? MessageConstants.USER_ACTIVE_SUCCESS : MessageConstants.USER_DEACTIVE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.USER_UPDATE_SUCCESS)));
    }
}