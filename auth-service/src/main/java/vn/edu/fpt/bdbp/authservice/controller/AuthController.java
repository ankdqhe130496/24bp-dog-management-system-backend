package vn.edu.fpt.bdbp.authservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.authservice.dto.AuthResponse;
import vn.edu.fpt.bdbp.authservice.dto.CommonDTO;
import vn.edu.fpt.bdbp.authservice.dto.LoginRequest;
import vn.edu.fpt.bdbp.authservice.dto.RegisterRequest;
import vn.edu.fpt.bdbp.authservice.entity.RevokedToken;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;
import vn.edu.fpt.bdbp.authservice.repository.RevokedTokenRepository;
import vn.edu.fpt.bdbp.authservice.repository.UserRepository;
import vn.edu.fpt.bdbp.authservice.service.UserService;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.service.JwtService;
import vn.edu.fpt.bdbp.common.service.RedisTokenService;

import java.time.LocalDateTime;
import java.util.Date;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final RevokedTokenRepository revokedTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final RedisTokenService redisTokenService;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails.getUsername());

        return ResponseEntity.ok(ApiResponse.success(new AuthResponse(token)));
    }

    @PostMapping("/register")
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('USER_CREATE')")
    public ResponseEntity<ApiResponse<String>> register(@RequestBody RegisterRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        UserEntity user = new UserEntity();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEnabled(true);

        userRepository.save(user);
        return ResponseEntity.ok(ApiResponse.success("Success"));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logout(HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.error("UNAUTHORIZED","Token invalid"));
        }

        String token = authHeader.substring(7);

        redisTokenService.revokeToken(token);

        return ResponseEntity.ok(ApiResponse.success("Logout successfully"));
    }

    @PutMapping("/password")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<Void>> changeMyPassword(
            @RequestBody CommonDTO.SelfChangePasswordDTO dto
    ) {
        userService.changeMyPassword(dto.oldPassword(), dto.newPassword());
        return ResponseEntity.ok(ApiResponse.success("Password changed", null));
    }

    public record SelfChangePasswordDTO(
            String oldPassword,
            String newPassword
    ) {}
}