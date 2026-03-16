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
import vn.edu.fpt.bdbp.authservice.service.UserService;
import vn.edu.fpt.bdbp.authservice.util.Constants;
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
    /**
     *
     * @return
     */
    @GetMapping
    @PreAuthorize("hasAuthority('USER_VIEW')")
    public ResponseEntity<ApiResponse<Page<UserDTO>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        return ResponseEntity.ok(
                ApiResponse.success(userService.getAllUsers(page, size))
        );
    }

    /**
     *
     * @return
     */
    @GetMapping("/stats")
    @PreAuthorize("hasAuthority('USER_VIEW')")
    public ApiResponse<DashboardResponse> getDashboardStats() {
        return ApiResponse.success(userService.getDashboard());
    }

    /**
     *
     * @param id
     * @param request
     * @return
     */
    @PutMapping("/{id}/assign")
    @PreAuthorize("hasAuthority('USER_VIEW')")
    public ResponseEntity<ApiResponse<String>> assignRole(
            @PathVariable Long id,
            @RequestBody AssignRoleRequest request
    ) {
        if(!roleService.isRoleExised(request.getRoleId())){
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.success(Constants.MESSAGE_ROLE_NOT_EXISTED));
        }
        userService.assignRole(id, request.getRoleId());
        return ResponseEntity.ok(ApiResponse.success(Constants.MESSAGE_ASSIGN_ROLE_SUCCESS));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> updateUser(
            @PathVariable Long id,
            @RequestBody UpdateUserRequest request
    ) {

        if (!userService.isUserExisted(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.success(Constants.MESSAGE_USER_NOT_EXISTED));
        }

        if (request.getRoleId() != null && !roleService.isRoleExised(request.getRoleId())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.success(Constants.MESSAGE_ROLE_NOT_EXISTED));
        }

        userService.updateUser(id, request);

        return ResponseEntity.ok(
                ApiResponse.success(Constants.MESSAGE_UPDATE_USER_SUCCESS)
        );
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> updateUserStatus(
            HttpServletRequest httpRequest,
            @PathVariable Long id,
            @RequestBody UpdateUserRequest request
    ) {

        if (!userService.isUserExisted(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.success(Constants.MESSAGE_USER_NOT_EXISTED));
        }

        userService.updateUserStatus(id, request.isEnabled());
        if(!request.isEnabled()){
            String authHeader = httpRequest.getHeader(CommonConstants.AUTHORIZATION_KEY);
            if (authHeader == null || !authHeader.startsWith(CommonConstants.TOKEN_PREFIX)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.error(ResponseCode.UNAUTHORIZED,CommonConstants.MESSAGE_TOKEN_INVALID));
            }
            String token = authHeader.substring(7);
            redisTokenService.revokeToken(token);
        }
        return ResponseEntity.ok(
                ApiResponse.success(Constants.MESSAGE_UPDATE_USER_STATUS_SUCCESS)
        );
    }
}