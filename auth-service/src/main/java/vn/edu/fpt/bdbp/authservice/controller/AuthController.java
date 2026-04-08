package vn.edu.fpt.bdbp.authservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.edu.fpt.bdbp.authservice.dto.AuthResponse;
import vn.edu.fpt.bdbp.authservice.dto.LoginRequest;
import vn.edu.fpt.bdbp.authservice.dto.RegisterRequest;
import vn.edu.fpt.bdbp.authservice.service.AuthService;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;
import vn.edu.fpt.bdbp.common.constants.MessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;

@RestController
@RequestMapping(ApiConstants.API_AUTH)
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;
    private final UserHistoryService userHistoryService;
    private final MessageSource messageSource;

    private String getMessage(String code, Object... args) {
        return messageSource.getMessage(code, args, LocaleContextHolder.getLocale());
    }

    private String getUsername(HttpServletRequest request) {
        return request.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {

        String token = authService.login(request);
        userHistoryService.log(request.getUsername(), "LOGIN", getMessage(MessageConstants.AUTH_LOGIN_ACTION), true, getMessage(MessageConstants.AUTH_LOGIN_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(new AuthResponse(token)));
    }

    @PostMapping("/register")
    @PreAuthorize("hasAuthority('USER_CREATE')")
    public ResponseEntity<ApiResponse<String>> register(@Valid @RequestBody RegisterRequest request,
                                                        HttpServletRequest httpRequest) {
        String username = getUsername(httpRequest);
        authService.register(request);
        userHistoryService.log(username, "REGISTER", getMessage(MessageConstants.AUTH_LOGOUT_ACTION), true, getMessage(MessageConstants.AUTH_LOGOUT_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(getMessage(MessageConstants.USER_REGISTER_SUCCESS)));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logout(HttpServletRequest request) {
        String authHeader = request.getHeader(ConfigConstants.AUTHORIZATION_KEY);
        String username = getUsername(request);
        if (authHeader == null || !authHeader.startsWith(ConfigConstants.TOKEN_PREFIX)) {
            throw new RuntimeException(MessageConstants.MESSAGE_TOKEN_INVALID);
        }
        String token = authHeader.substring(7);
        authService.logout(token);
        userHistoryService.log(username, "LOGOUT", getMessage(MessageConstants.USER_REGISTER_ACTION), true, getMessage(MessageConstants.AUTH_LOGOUT_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(getMessage(MessageConstants.AUTH_LOGIN_SUCCESS)));
    }
}