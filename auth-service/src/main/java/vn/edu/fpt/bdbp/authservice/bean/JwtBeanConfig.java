package vn.edu.fpt.bdbp.authservice.bean;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import vn.edu.fpt.bdbp.common.service.JwtService;

@Configuration
@PropertySource(
        value = "classpath:common.properties",
        ignoreResourceNotFound = true
)
public class JwtBeanConfig {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    @Bean
    public JwtService jwtService() {
        return new JwtService(secret, expiration);
    }
}