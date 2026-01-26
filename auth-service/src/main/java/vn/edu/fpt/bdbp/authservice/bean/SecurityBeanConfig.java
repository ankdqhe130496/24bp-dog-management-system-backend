package vn.edu.fpt.bdbp.authservice.bean;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetailsService;
import vn.edu.fpt.bdbp.common.security.JwtAccessDeniedHandler;
import vn.edu.fpt.bdbp.common.security.JwtAuthEntryPoint;
import vn.edu.fpt.bdbp.common.security.JwtAuthenticationFilter;
import vn.edu.fpt.bdbp.common.service.JwtService;
import vn.edu.fpt.bdbp.common.service.RedisTokenService;

@Configuration
public class SecurityBeanConfig {

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(
            JwtService jwtService,
            UserDetailsService userDetailsService,
            RedisTokenService redisTokenService
    ) {
        return new JwtAuthenticationFilter(jwtService, userDetailsService, redisTokenService);
    }

    @Bean
    public JwtAuthEntryPoint jwtAuthEntryPoint() {
        return new JwtAuthEntryPoint();
    }

    @Bean
    public JwtAccessDeniedHandler jwtAccessDeniedHandler() {
        return new JwtAccessDeniedHandler();
    }
}