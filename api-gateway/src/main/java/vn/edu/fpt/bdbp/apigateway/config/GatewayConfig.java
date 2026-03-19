package vn.edu.fpt.bdbp.apigateway.config;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.cloud.netflix.hystrix.EnableHystrix;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;

/**
 * Config gateway
 * * CREATE BY: AnKDQ
 */
@Configuration
@EnableHystrix
@Slf4j
public class GatewayConfig {
    @Autowired
    private GateWayFilter filter;

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        log.info("RouteLocator loading...");
        return builder.routes()
                .route("unit-service", r -> r.path(CommonConstants.API_PREFIX + "/units/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://unit-service"))

                // AUTH-SERVICE
                .route("auth-service", r -> r.path(CommonConstants.API_PREFIX + "/auth/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://auth-service"))
                .route("user-service", r -> r.path(CommonConstants.API_PREFIX + "/users/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://auth-service"))
                .route("user-service", r -> r.path(CommonConstants.API_PREFIX + "/roles/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://auth-service"))
                .route("user-service", r -> r.path(CommonConstants.API_PREFIX + "/permissions/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://auth-service"))
                // END AUTH-SERVICE

                // VET-SERVICE
                .route("vet-service", r -> r.path(CommonConstants.API_PREFIX + "/drugs/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                .route("vet-service", r -> r.path(CommonConstants.API_PREFIX + "/medical-records/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                .route("vet-service", r -> r.path(CommonConstants.API_PREFIX + "/dewormings/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                .route("vet-service", r -> r.path(CommonConstants.API_PREFIX + "/visits/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                .route("vet-service", r -> r.path(CommonConstants.API_PREFIX + "/vaccinations/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                .route("vet-service", r -> r.path(CommonConstants.API_PREFIX + "/appointments/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                // END VET-SERVICE

                .route("training-service", r -> r.path(CommonConstants.API_PREFIX + "/subjects/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://training-service"))
                .route("training-service", r -> r.path(CommonConstants.API_PREFIX + "/term-subjects/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://training-service"))
                .route("training-service", r -> r.path(CommonConstants.API_PREFIX + "/semesters/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://training-service"))
                .route("training-service", r -> r.path(CommonConstants.API_PREFIX + "/mark-types/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://training-service"))
                .route("training-service", r -> r.path(CommonConstants.API_PREFIX + "/training-schedules/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://training-service"))

                .route("dog-service", r -> r.path(CommonConstants.API_PREFIX + "/api/dogs/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://dog-service"))

                .route("notification-service", r -> r.path(CommonConstants.API_PREFIX + "/notifications/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://notification-service"))

                //  Route WebSocket (lb:ws:// để giữ kết nối ổn định)
                .route("notification-websocket", r -> r.path("/ws/**")
                        .uri("lb:ws://notification-service"))


                .build();
    }

    @PostConstruct
    public void init() {
        log.info("AuthenticationFilter bean loaded: {}", this);
    }
}