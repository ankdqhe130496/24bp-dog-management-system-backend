package vn.edu.fpt.bdbp.authservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.authservice.dto.AssignRoleRequest;
import vn.edu.fpt.bdbp.authservice.dto.DashboardResponse;
import vn.edu.fpt.bdbp.authservice.dto.UpdateUserRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserDTO;
import vn.edu.fpt.bdbp.authservice.service.RedisTokenService;
import vn.edu.fpt.bdbp.authservice.service.RoleService;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.service.UserService;
import vn.edu.fpt.bdbp.authservice.util.Constants;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import vn.edu.fpt.bdbp.common.util.ResponseCode;

import java.util.List;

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
    private final RoleService roleService;
    private final RedisTokenService redisTokenService;
    private final UserHistoryService userHistoryService;
    /**
     *
     * @return
     */
    @GetMapping
    @PreAuthorize("hasAuthority('USER_VIEW')")
    public ResponseEntity<ApiResponse<Page<UserDTO>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        userHistoryService.log(username , "USER_VIEW", "Xem danh sách người dùng", true, MessageConstants.VIEW_USER_LIST_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(userService.getAllUsers(page, size)));
    }

    /**
     *
     * @return
     */
    @GetMapping("/stats")
    @PreAuthorize("hasAuthority('USER_VIEW')")
    public ApiResponse<DashboardResponse> getDashboardStats(HttpServletRequest httpRequest) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        userHistoryService.log(username , "USER_VIEW", "Xem bảng tổng quan", true, MessageConstants.VIEW_USER_DASHBOARD_SUCCESS);
        return ApiResponse.success(userService.getDashboard());
    }

    /**
     *
     * @param id
     * @param request
     * @return
     */
    @PutMapping("/{id}/assign")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> assignRole(
            @PathVariable Long id,
            @RequestBody AssignRoleRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        if(!roleService.isRoleExised(request.getRoleId())){
            userHistoryService.log(username , "USER_UPDATE", "Phân quyền", false, MessageConstants.ROLE_NOT_EXISTED);
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.success(MessageConstants.ROLE_NOT_EXISTED));
        }
        userService.assignRole(id, request.getRoleId());
        userHistoryService.log(username , "USER_UPDATE", "Phân quyền", true, MessageConstants.ASSIGN_ROLE_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(MessageConstants.ASSIGN_ROLE_SUCCESS));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> updateUser(
            @PathVariable Long id,
            @RequestBody UpdateUserRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        if (!userService.isUserExisted(id)) {
            userHistoryService.log(username , "USER_UPDATE", "Cập nhật thông tin người dùng", false, MessageConstants.USER_NOT_EXISTED);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.success(MessageConstants.USER_NOT_EXISTED));
        }

        if (request.getRoleId() != null && !roleService.isRoleExised(request.getRoleId())) {
            userHistoryService.log(username , "USER_UPDATE", "Cập nhật thông tin người dùng", false, MessageConstants.ROLE_NOT_EXISTED);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.success(MessageConstants.ROLE_NOT_EXISTED));
        }

        userService.updateUser(id, request);
        userHistoryService.log(username , "USER_UPDATE", "Cập nhật thông tin người dùng", true, MessageConstants.UPDATE_USER_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(MessageConstants.UPDATE_USER_SUCCESS));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> updateUserStatus(
            HttpServletRequest httpRequest,
            @PathVariable Long id,
            @RequestBody UpdateUserRequest request
    ) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        if (!userService.isUserExisted(id)) {
            userHistoryService.log(username , "USER_UPDATE", request.isEnabled() ? "Kích hoạt" : "Vô hiệu", false, MessageConstants.USER_NOT_EXISTED);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.success(MessageConstants.USER_NOT_EXISTED));
        }
        userHistoryService.log(username , "USER_UPDATE", request.isEnabled() ? "Kích hoạt" : "Vô hiệu", true, MessageConstants.UPDATE_USER_STATUS_SUCCESS);
        userService.updateUserStatus(id, request.isEnabled());
        return ResponseEntity.ok(ApiResponse.success(MessageConstants.UPDATE_USER_STATUS_SUCCESS));
    }
}