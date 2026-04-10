package vn.edu.fpt.bdbp.dogservice.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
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

/**
 * Filter đọc header X-Username, X-Authorities do API Gateway gửi xuống và set Authentication vào SecurityContext.
 */
@Component
@Slf4j
public class DogFilter extends OncePerRequestFilter {

    /** Đọc X-Username và X-Authorities (phân cách bằng dấu phẩy), tạo Authentication và set vào SecurityContext. */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        log.info("doFilterInternal");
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
                log.info("check");
                Authentication auth =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                authorities
                        );

                SecurityContextHolder.getContext().setAuthentication(auth);
                log.info("Authorities in filter = {}",
                        SecurityContextHolder.getContext().getAuthentication().getAuthorities()
                );
                log.info(auth.toString());
            }
        }


        filterChain.doFilter(request, response);
    }
}
