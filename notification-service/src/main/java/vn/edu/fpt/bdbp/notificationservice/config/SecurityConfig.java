package vn.edu.fpt.bdbp.notificationservice.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import vn.edu.fpt.bdbp.notificationservice.security.NotificationAccessDeniedHandler;
import vn.edu.fpt.bdbp.notificationservice.security.NotificationFilter;


@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final NotificationFilter notificationFilter;
    private final NotificationAccessDeniedHandler notificationAccessDeniedHandler;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                )
                .exceptionHandling(ex -> ex
                        .accessDeniedHandler(notificationAccessDeniedHandler))
                .addFilterBefore(
                        notificationFilter,
                        AuthorizationFilter.class
                );

        return http.build();
    }
}
