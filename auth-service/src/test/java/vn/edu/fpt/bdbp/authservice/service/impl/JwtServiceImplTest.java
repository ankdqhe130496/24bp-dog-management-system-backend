package vn.edu.fpt.bdbp.authservice.service.impl;

import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import vn.edu.fpt.bdbp.authservice.service.JwtService;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;

import java.util.Date;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class JwtServiceImplTest {

    @InjectMocks
    private JwtServiceImpl jwtService;

    private UserDetails userDetails;

    @BeforeEach
    void setUp() {
        userDetails = new User(
                "admin",
                "password",
                true,
                true,
                true,
                true,
                List.of(
                        new SimpleGrantedAuthority("ROLE_ADMIN"),
                        new SimpleGrantedAuthority("USER_READ")
                )
        );
    }

    @Test
    void generateToken_ShouldCreateValidToken() {
        String token = jwtService.generateToken(userDetails);

        assertNotNull(token);
        assertThat(token.split("\\.")).hasSize(3); // JWT có 3 phần: header.payload.signature
    }

    @Test
    void extractExpiration_ShouldReturnCorrectExpirationDate() {
        String token = jwtService.generateToken(userDetails);
        Date expiration = jwtService.extractExpiration(token);

        assertNotNull(expiration);
        assertTrue(expiration.after(new Date()));
    }

    @Test
    void extractJti_ShouldReturnValidJti() {
        String token = jwtService.generateToken(userDetails);
        String jti = jwtService.extractJti(token);

        assertNotNull(jti);
        assertThat(jti).isNotBlank();
    }

    @Test
    void isTokenValid_ValidToken_ShouldReturnTrue() {
        String token = jwtService.generateToken(userDetails);
        boolean isValid = jwtService.isInvalid(token);
        assertFalse(isValid);
    }

}