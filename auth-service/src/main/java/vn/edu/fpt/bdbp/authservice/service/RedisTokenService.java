package vn.edu.fpt.bdbp.authservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.service.JwtService;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class RedisTokenService {

    private static final String PREFIX = "revoked:jti:";

    private final StringRedisTemplate redisTemplate;

    private final JwtService jwtService;


    public void revokeToken(String token) {
        String jti = jwtService.extractJti(token);
        long ttlMillis = jwtService.extractExpiration(token).getTime()
                - System.currentTimeMillis();

        if (ttlMillis > 0) {
            redisTemplate.opsForValue()
                    .set(PREFIX + jti, "1", ttlMillis, TimeUnit.MILLISECONDS);
        }
    }

    public boolean isTokenRevoked(String token) {
        String jti = jwtService.extractJti(token);
        return redisTemplate.hasKey(PREFIX + jti);
    }
}
