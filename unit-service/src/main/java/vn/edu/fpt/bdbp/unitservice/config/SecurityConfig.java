package vn.edu.fpt.bdbp.unitservice.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import vn.edu.fpt.bdbp.unitservice.security.UnitAccessDeniedHandler;
import vn.edu.fpt.bdbp.unitservice.security.UnitFilter;


@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final UnitFilter unitFilter;
    private final UnitAccessDeniedHandler unitAccessDeniedHandler;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                )
                .exceptionHandling(ex -> ex
                        .accessDeniedHandler(unitAccessDeniedHandler))
                .addFilterBefore(
                        unitFilter,
                        AuthorizationFilter.class
                );

        return http.build();
    }
}
