package vn.edu.fpt.bdbp.authservice.security;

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
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import vn.edu.fpt.bdbp.authservice.service.RedisTokenService;
import vn.edu.fpt.bdbp.authservice.service.JwtService;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private final RedisTokenService redisTokenService;

    /**
     *
     * @param request
     * @param response
     * @param filterChain
     * @throws ServletException
     * @throws IOException
     */
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        log.info("doFilterInternal");

        String uri = request.getRequestURI();
        String method = request.getMethod();

        log.info("Incoming request: {} {}", method, uri);

        log.info(request.getHeader(CommonConstants.HEADER_X_USERNAME_KEY));
        log.info(request.getHeader(CommonConstants.HEADER_X_AUTHORITIES_KEY));
        String authHeader = request.getHeader(CommonConstants.HEADER_X_AUTHORITIES_KEY);
        if(authHeader != null){
            List<SimpleGrantedAuthority> authorities =
                    Arrays.stream(authHeader.split(","))
                            .map(SimpleGrantedAuthority::new)
                            .toList();
            String username = request.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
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

    /**
     *
     * @param request
     * @return
     */
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return request.getServletPath().startsWith("/api/auth/");
    }
}
