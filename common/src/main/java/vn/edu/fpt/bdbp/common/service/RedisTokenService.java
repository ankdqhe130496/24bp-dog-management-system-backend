package vn.edu.fpt.bdbp.common.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisTokenService {

    private static final String PREFIX = "revoked:jti:";

    private final StringRedisTemplate redisTemplate;
    private final JwtService jwtService;

    public RedisTokenService(StringRedisTemplate redisTemplate,
                             JwtService jwtService) {
        this.redisTemplate = redisTemplate;
        this.jwtService = jwtService;
    }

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
