package vn.edu.fpt.bdbp.authservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import vn.edu.fpt.bdbp.authservice.service.JwtService;

import java.util.Date;
import java.util.concurrent.TimeUnit;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)   // ← Thêm dòng này
class RedisTokenServiceImplTest {

    @Mock
    private StringRedisTemplate redisTemplate;

    @Mock
    private JwtService jwtService;

    @Mock
    private ValueOperations<String, String> valueOperations;

    @InjectMocks
    private RedisTokenServiceImpl redisTokenService;

    @BeforeEach
    void setUp() {
        // Làm lenient để tránh UnnecessaryStubbingException
        lenient().when(redisTemplate.opsForValue()).thenReturn(valueOperations);
    }

    @Test
    void revokeToken_ShouldStoreInRedisWithTTL() {
        String token = "sample.jwt.token";
        String jti = "123e4567-e89b-12d3-a456-426614174000";
        Date expiration = new Date(System.currentTimeMillis() + 3600000);

        when(jwtService.extractJti(token)).thenReturn(jti);
        when(jwtService.extractExpiration(token)).thenReturn(expiration);

        redisTokenService.revokeToken(token);

        verify(valueOperations).set(
                eq("revoked:jti:" + jti),
                eq("1"),
                anyLong(),
                eq(TimeUnit.MILLISECONDS)
        );
    }

    @Test
    void revokeToken_WhenTokenAlreadyExpired_ShouldNotStore() {
        String token = "expired.token";
        Date expiration = new Date(System.currentTimeMillis() - 10000);

        when(jwtService.extractJti(token)).thenReturn("old-jti");
        when(jwtService.extractExpiration(token)).thenReturn(expiration);

        redisTokenService.revokeToken(token);

        verify(valueOperations, never()).set(anyString(), anyString(), anyLong(), any());
    }

}