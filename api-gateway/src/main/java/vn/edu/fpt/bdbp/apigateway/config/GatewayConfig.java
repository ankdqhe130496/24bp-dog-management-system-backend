package vn.edu.fpt.bdbp.apigateway.config;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.cloud.netflix.hystrix.EnableHystrix;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Config gateway
 *  *
 *  *
 *  * CREATE BY: AnKDQ
 *  * CREATE DATE: 25/01/2026
 *  * UPDATE BY: ANKDQ
 *  * UPDATE DATE: 06/02/2026
 */
@Configuration
@EnableHystrix
@Slf4j
public class GatewayConfig {
    @Autowired
    private GateWayFilter filter;

    /**
     * Config router
     *
     * @param builder
     * @return
     *
     */
    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        log.info("RouteLocator");
        return builder.routes()
                .route("unit-service", r -> r.path("/api/units/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://unit-service"))

                .route("auth-service", r -> r.path("/api/auth/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://auth-service"))

                .route("user-service", r -> r.path("/api/users/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://auth-service"))

                .route("vet-service", r -> r.path("/api/drugs/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                .route("vet-service", r -> r.path("/api/medical-records/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                .route("training-service", r -> r.path("/api/subjects/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://training-service"))
                .route("training-service", r -> r.path("/api/semesters/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://training-service"))
                .route("training-service", r -> r.path("/api/mark-types/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://training-service"))
                .build();

    }
    @PostConstruct
    public void init() {
        log.info("AuthenticationFilter bean loaded: {}", this);
    }
}