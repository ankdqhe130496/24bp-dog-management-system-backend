package vn.edu.fpt.bdbp.authservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.edu.fpt.bdbp.authservice.dto.AuthResponse;
import vn.edu.fpt.bdbp.authservice.dto.LoginRequest;
import vn.edu.fpt.bdbp.authservice.dto.RegisterRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;
import vn.edu.fpt.bdbp.authservice.service.*;
import vn.edu.fpt.bdbp.authservice.util.Constants;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.util.ResponseCode;


/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 11/03/2026
 */
@RestController
@RequestMapping(CommonConstants.API_AUTH)
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final RedisTokenService redisTokenService;
    private final RoleService roleService;
    private final UserHistoryService userHistoryService;

    /**
     *
     *
     * @param request
     * @return
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginRequest request) {
        log.info("login : start" );
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        log.info("login :" + authentication.getName());
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails);
        UserHistoryLogRequest logRequest = new UserHistoryLogRequest();

        userHistoryService.log(request.getUsername(), "LOGIN", "Đăng nhập", true, "Đăng nhập thành công");
        return ResponseEntity.ok(ApiResponse.success(new AuthResponse(token)));
    }

    /**
     *
     *
     * @param request
     * @return
     */
    @PostMapping("/register")
    @PreAuthorize("hasAuthority('USER_CREATE')")
    public ResponseEntity<ApiResponse<String>> register(@RequestBody RegisterRequest request) {

        if (userService.isExistedByUsername(request.getUsername())) {
            userHistoryService.log(request.getUsername(), "USER_CREATE", "Đăng kí", false, MessageConstants.USERNAME_EXISTED);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(ResponseCode.ERROR,MessageConstants.USERNAME_EXISTED));
        }
        log.info("{}id", request.getRoleId());
        UserEntity user = new UserEntity();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        RoleEntity role = roleService.findById(request.getRoleId()).orElse(null);
        if(role == null){
            userHistoryService.log(request.getUsername(), "USER_CREATE", "Đăng kí", false, MessageConstants.ROLE_NOT_EXISTED);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(ResponseCode.ERROR, MessageConstants.ROLE_NOT_EXISTED));
        }
        user.setRole(role);
        user.setEnabled(true);
        user.setUnitId(request.getUnitId());
        userService.save(user);
        userHistoryService.log(request.getUsername(), "USER_CREATE", "Đăng kí", true, MessageConstants.REGISTER_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(MessageConstants.REGISTER_SUCCESS));
    }

    /**

     * @param request
     * @return
     */
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logout(HttpServletRequest request) {

        String authHeader = request.getHeader(CommonConstants.AUTHORIZATION_KEY);
        String username = request.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        if (authHeader == null || !authHeader.startsWith(CommonConstants.TOKEN_PREFIX)) {
            userHistoryService.log(username != null ? username : "Không xác định", "LOGOUT", "Đăng xuất", false, CommonConstants.MESSAGE_TOKEN_INVALID);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.error(ResponseCode.UNAUTHORIZED,CommonConstants.MESSAGE_TOKEN_INVALID));
        }
        String token = authHeader.substring(7);
        redisTokenService.revokeToken(token);
        userHistoryService.log(username , "LOGOUT", "Đăng xuất", true, MessageConstants.LOGOUT_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(MessageConstants.LOGOUT_SUCCESS));
    }
}