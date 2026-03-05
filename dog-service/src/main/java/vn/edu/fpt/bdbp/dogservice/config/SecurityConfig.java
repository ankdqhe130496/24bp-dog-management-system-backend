package vn.edu.fpt.bdbp.dogservice.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import vn.edu.fpt.bdbp.dogservice.security.DogAccessDeniedHandler;
import vn.edu.fpt.bdbp.dogservice.security.DogFilter;

/**
 * Cấu hình bảo mật: tắt CSRF, permitAll, thêm DogFilter (đọc X-Username, X-Authorities từ Gateway), xử lý access denied.
 */
@Slf4j
@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final DogFilter dogFilter;
    private final DogAccessDeniedHandler dogAccessDeniedHandler;

    /** Chuỗi filter: DogFilter trước AuthorizationFilter, access denied → DogAccessDeniedHandler. */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                )
                .exceptionHandling(ex -> ex
                        .accessDeniedHandler(dogAccessDeniedHandler))
                .addFilterBefore(
                        dogFilter,
                        AuthorizationFilter.class
                );

        return http.build();
    }
}
