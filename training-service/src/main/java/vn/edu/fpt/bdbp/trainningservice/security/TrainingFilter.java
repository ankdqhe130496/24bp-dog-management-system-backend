package vn.edu.fpt.bdbp.trainningservice.security;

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
import vn.edu.fpt.bdbp.common.constants.CommonConstants;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
@Slf4j
@Component
public class TrainingFilter extends OncePerRequestFilter {
    /**
     *
     * @param request
     * @param response
     * @param filterChain
     * @throws ServletException
     * @throws IOException
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
        log.info("doFilterInternal");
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

