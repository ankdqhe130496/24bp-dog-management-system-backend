package vn.edu.fpt.bdbp.trainningservice.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import vn.edu.fpt.bdbp.trainningservice.security.TrainingAccessDeniedHandler;
import vn.edu.fpt.bdbp.trainningservice.security.TrainingFilter;
import vn.edu.fpt.bdbp.trainningservice.security.TrainingAccessDeniedHandler;
import vn.edu.fpt.bdbp.trainningservice.security.TrainingFilter;

/**
 * CREATE BY: Hoclhhe176114
 * CREATE DATE:6/2/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
@Slf4j
@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final TrainingFilter TrainingFilter;
    private final TrainingAccessDeniedHandler unitAccessDeniedHandler;

    /**
     *
     * @param http
     * @return
     * @throws Exception
     */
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
                        TrainingFilter,
                        AuthorizationFilter.class
                );

        return http.build();
    }
}