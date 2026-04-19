package vn.edu.fpt.bdbp.dogservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

/**
 * Bật {@link org.springframework.security.access.prepost.PreAuthorize} trên method khi dùng
 * {@link org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest}.
 * Import vào từng lớp {@code @WebMvcTest(...)} cùng {@code @AutoConfigureMockMvc(addFilters = false)}.
 */
@Configuration
@EnableMethodSecurity
public class WebMvcMethodSecurityImport {
}
