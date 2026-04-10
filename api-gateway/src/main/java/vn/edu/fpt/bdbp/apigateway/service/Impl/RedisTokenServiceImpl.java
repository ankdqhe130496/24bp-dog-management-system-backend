package vn.edu.fpt.bdbp.apigateway.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.apigateway.service.JwtService;
import vn.edu.fpt.bdbp.apigateway.service.RedisTokenService;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class RedisTokenServiceImpl implements RedisTokenService {

    private static final String PREFIX = "revoked:jti:";

    private final StringRedisTemplate redisTemplate;
    private final JwtService jwtService;

    @Override
    public boolean isTokenRevoked(String token) {
        String jti = jwtService.extractJti(token);
        return redisTemplate.opsForValue().get(PREFIX + jti) != null;
    }
}