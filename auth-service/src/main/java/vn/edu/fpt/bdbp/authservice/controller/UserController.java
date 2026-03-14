package vn.edu.fpt.bdbp.authservice.controller;

import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.authservice.dto.AssignRoleRequest;
import vn.edu.fpt.bdbp.authservice.dto.UpdateUserStatusRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserDTO;
import vn.edu.fpt.bdbp.authservice.service.RoleService;
import vn.edu.fpt.bdbp.authservice.service.UserService;
import vn.edu.fpt.bdbp.authservice.util.Constants;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;
import vn.edu.fpt.bdbp.authservice.repository.UserRepository;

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
@RequestMapping(CommonConstants.API_PREFIX + "/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final RoleService roleService;

    /**
     *
     * @return
     */
    @GetMapping
    @PreAuthorize("hasAuthority('USER_VIEW')")
    public ResponseEntity<ApiResponse<List<UserDTO>>> getAllUsers() {
        return ResponseEntity.ok(ApiResponse.success(userService.getAllUsers()));
    }

    /**
     *
     * @param id
     * @param request
     * @return
     */
    @PutMapping("/{id}/role")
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
            @RequestBody UserDTO request
    ) {

        if (!userService.isUserExisted(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.success(Constants.MESSAGE_USER_NOT_EXISTED));
        }

        if (request.getRole() != null && !roleService.isRoleExised(request.getRole().getId())) {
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
            @PathVariable Long id,
            @RequestBody UpdateUserStatusRequest request
    ) {

        if (!userService.isUserExisted(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.success(Constants.MESSAGE_USER_NOT_EXISTED));
        }

        userService.updateUserStatus(id, request.isEnabled());

        return ResponseEntity.ok(
                ApiResponse.success(Constants.MESSAGE_UPDATE_USER_STATUS_SUCCESS)
        );
    }
}