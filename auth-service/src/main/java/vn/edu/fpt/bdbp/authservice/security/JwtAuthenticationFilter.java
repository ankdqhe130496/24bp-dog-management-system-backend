package vn.edu.fpt.bdbp.authservice.security;

import jakarta.annotation.Nonnull;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            @Nonnull HttpServletResponse response,
            @Nonnull FilterChain filterChain
    ) throws ServletException, IOException {
        log.info("doFilterInternal");

        String uri = request.getRequestURI();
        String method = request.getMethod();
        log.info("Incoming request: {} {}", method, uri);
        log.info(request.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY));
        log.info(request.getHeader(ConfigConstants.HEADER_X_AUTHORITIES_KEY));
        String authHeader = request.getHeader(ConfigConstants.HEADER_X_AUTHORITIES_KEY);
        if(authHeader != null){
            List<SimpleGrantedAuthority> authorities =
                    Arrays.stream(authHeader.split(","))
                            .map(SimpleGrantedAuthority::new)
                            .toList();
            String username = request.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
            if (!authorities.isEmpty() && username != null) {
                Authentication auth =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                authorities
                        );

                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }
        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return request.getServletPath().startsWith("/api/auth/");
    }
}
