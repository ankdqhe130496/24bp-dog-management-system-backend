package vn.edu.fpt.bdbp.authservice.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.service.JwtService;
import vn.edu.fpt.bdbp.authservice.service.RedisTokenService;

import java.util.concurrent.TimeUnit;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 11/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 11/03/2026
 */
@Service
@RequiredArgsConstructor
public class RedisTokenServiceImpl implements RedisTokenService {

    private static final String PREFIX = "revoked:jti:";

    private final StringRedisTemplate redisTemplate;
    private final JwtService jwtService;

    @Override
    public void revokeToken(String token) {
        String jti = jwtService.extractJti(token);
        long ttlMillis = jwtService.extractExpiration(token).getTime()
                - System.currentTimeMillis();

        if (ttlMillis > 0) {
            redisTemplate.opsForValue()
                    .set(PREFIX + jti, "1", ttlMillis, TimeUnit.MILLISECONDS);
        }
    }

    @Override
    public boolean isTokenRevoked(String token) {
        String jti = jwtService.extractJti(token);
        return redisTemplate.opsForValue().get(PREFIX + jti) != null;
    }
}