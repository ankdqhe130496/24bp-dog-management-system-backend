package vn.edu.fpt.bdbp.authservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import vn.edu.fpt.bdbp.authservice.dto.LoginRequest;
import vn.edu.fpt.bdbp.authservice.dto.RegisterRequest;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.repository.RoleRepository;
import vn.edu.fpt.bdbp.authservice.service.JwtService;
import vn.edu.fpt.bdbp.authservice.service.RedisTokenService;
import vn.edu.fpt.bdbp.authservice.service.UserService;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock private UserService userService;
    @Mock private RoleRepository roleRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private RedisTokenService redisTokenService;
    @Mock private MessageUtil messageUtil;
    @Mock private AuthenticationManager authenticationManager;
    @Mock private JwtService jwtService;

    @InjectMocks
    private AuthServiceImpl authService;

    private LoginRequest loginRequest;
    private RegisterRequest registerRequest;

    @BeforeEach
    void setUp() {
        loginRequest = new LoginRequest();
        loginRequest.setUsername("admin");
        loginRequest.setPassword("Password@123");

        registerRequest = new RegisterRequest();
        registerRequest.setUsername("newuser");
        registerRequest.setPassword("Password@123");
        registerRequest.setRoleId(1L);
        registerRequest.setUnitId(1L);
    }

    // =========================
    // LOGIN SUCCESS
    // =========================
    @Test
    void login_success_shouldReturnJwtToken() {

        Authentication authentication = mock(Authentication.class);
        UserDetails userDetails = mock(UserDetails.class);

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);

        when(authentication.getPrincipal()).thenReturn(userDetails);
        when(jwtService.generateToken(userDetails)).thenReturn("jwt.token.here");

        String result = authService.login(loginRequest);

        assertNotNull(result);
        assertEquals("jwt.token.here", result);

        verify(authenticationManager, times(1))
                .authenticate(any(UsernamePasswordAuthenticationToken.class));

        verify(jwtService, times(1)).generateToken(userDetails);
    }

    // =========================
    // REGISTER SUCCESS
    // =========================
    @Test
    void register_success_shouldSaveUser() {

        RoleEntity role = new RoleEntity();
        role.setId(1L);
        role.setName("USER");

        when(userService.existsByUsername("newuser")).thenReturn(false);
        when(roleRepository.findById(1L)).thenReturn(Optional.of(role));
        when(passwordEncoder.encode("Password@123")).thenReturn("encoded-password");

        authService.register(registerRequest);

        verify(userService, times(1)).save(argThat(user ->
                user != null &&
                        "newuser".equals(user.getUsername()) &&
                        "encoded-password".equals(user.getPassword())
        ));
    }

    // =========================
    // REGISTER - USER EXISTS
    // =========================
    @Test
    void register_shouldThrowException_whenUsernameExists() {

        when(userService.existsByUsername("newuser")).thenReturn(true);
        when(messageUtil.getMessage(anyString())).thenReturn("Username already exists");

        BadRequestException ex = assertThrows(
                BadRequestException.class,
                () -> authService.register(registerRequest)
        );

        assertEquals("Username already exists", ex.getMessage());

        verify(userService, never()).save(any());
    }
    @Test
    void register_Success() {
        when(userService.existsByUsername(anyString())).thenReturn(false);
        when(roleRepository.findById(anyLong())).thenReturn(Optional.of(new RoleEntity()));
        when(passwordEncoder.encode(anyString())).thenReturn("hashedPassword");

        authService.register(registerRequest);

        verify(userService).save(any());
    }

    @Test
    void login_Success_ShouldReturnToken() {
        Authentication auth = mock(Authentication.class);
        UserDetails userDetails = mock(UserDetails.class);

        when(authenticationManager.authenticate(any())).thenReturn(auth);
        when(auth.getPrincipal()).thenReturn(userDetails);
        when(jwtService.generateToken(userDetails)).thenReturn("fake-jwt-token");

        var response = authService.login(loginRequest);

        assertNotNull(response);
        assertEquals("fake-jwt-token", response);
    }

    @Test
    void logout_Success() {
        String token = "some-token";
        authService.logout(token);

        // Kiểm tra xem có gọi đến redisTokenService để revoke không
        verify(redisTokenService).revokeToken("some-token");
    }
    // =========================
    // REGISTER - ROLE NOT FOUND
    // =========================
    @Test
    void register_shouldThrowException_whenRoleNotFound() {

        when(userService.existsByUsername("newuser")).thenReturn(false);
        when(roleRepository.findById(1L)).thenReturn(Optional.empty());

        BadRequestException ex = assertThrows(
                BadRequestException.class,
                () -> authService.register(registerRequest)
        );

        assertEquals("role.not.existed", ex.getMessage());

        verify(userService, never()).save(any());
    }

    // =========================
    // LOGIN FAIL
    // =========================
    @Test
    void login_shouldThrowException_whenAuthenticationFails() {

        when(authenticationManager.authenticate(any()))
                .thenThrow(new RuntimeException("Bad credentials"));

        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> authService.login(loginRequest)
        );

        assertEquals("Bad credentials", ex.getMessage());

        verify(jwtService, never()).generateToken(any());
    }
}