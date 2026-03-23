package vn.edu.fpt.bdbp.authservice.service.Impl;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.service.JwtService;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.util.DateUtil;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.UUID;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 11/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 11/03/2026
 */
@Service
@RequiredArgsConstructor
public class JwtServiceImpl implements JwtService {

    private Key getSignKey() {
        String secret = CommonConstants.SECRET_KEY;
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public String generateToken(UserDetails userDetails) {

        List<String> authorities = userDetails.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        long expiration = CommonConstants.EXPIRATION;
        return Jwts.builder()
                .setId(UUID.randomUUID().toString())
                .setSubject(userDetails.getUsername())
                .claim(CommonConstants.USERNAME_KEY, userDetails.getUsername())
                .claim(CommonConstants.AUTHORITIES_KEY, authorities)
                .setIssuedAt(Date.from(DateUtil.toInstant(DateUtil.now())))
                .setExpiration(Date.from(DateUtil.toInstant(DateUtil.now()).plusMillis(expiration)))
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    @Override
    public Date extractExpiration(String token) {
        return extractAllClaims(token).getExpiration();
    }

    @Override
    public String extractJti(String token) {
        return extractAllClaims(token).getId();
    }
}