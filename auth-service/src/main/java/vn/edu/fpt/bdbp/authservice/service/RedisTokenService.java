package vn.edu.fpt.bdbp.authservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.service.JwtService;

import java.util.concurrent.TimeUnit;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
public interface RedisTokenService {

    void revokeToken(String token);

    boolean isTokenRevoked(String token);
}