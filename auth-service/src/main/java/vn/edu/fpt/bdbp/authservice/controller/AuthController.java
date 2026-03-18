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
    private final AuthService authService;
    private final UserHistoryService userHistoryService;

    private String getUsername(HttpServletRequest request) {
        return request.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails);
        userHistoryService.log(request.getUsername(), "LOGIN", "Đăng nhập", true, MessageConstants.LOGIN_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(new AuthResponse(token)));
    }

    @PostMapping("/register")
    @PreAuthorize("hasAuthority('USER_CREATE')")
    public ResponseEntity<ApiResponse<String>> register(@RequestBody RegisterRequest request,
                                                        HttpServletRequest httpRequest) {
        String username = getUsername(httpRequest);
        userHistoryService.log(username, "LOGOUT", "Đăng xuất", true, MessageConstants.LOGOUT_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(MessageConstants.REGISTER_SUCCESS));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logout(HttpServletRequest request) {
        String authHeader = request.getHeader(CommonConstants.AUTHORIZATION_KEY);
        String username = getUsername(request);
        if (authHeader == null || !authHeader.startsWith(CommonConstants.TOKEN_PREFIX)) {
            throw new RuntimeException(CommonConstants.MESSAGE_TOKEN_INVALID);
        }
        String token = authHeader.substring(7);
        userHistoryService.log(username, "USER_CREATE", "Đăng kí", true, MessageConstants.REGISTER_SUCCESS);
        return ResponseEntity.ok(ApiResponse.success(MessageConstants.LOGOUT_SUCCESS));
    }
}