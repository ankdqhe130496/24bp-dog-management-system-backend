package vn.edu.fpt.bdbp.vetservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

/**
 * Bật {@link org.springframework.security.access.prepost.PreAuthorize} khi dùng {@link org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest}.
 */
@Configuration
@EnableMethodSecurity
public class WebMvcMethodSecurityImport {
}
