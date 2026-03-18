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
                .route("unit-service", r -> r.path(CommonConstants.API_PREFIX + "/units/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://unit-service"))
                // AUTH-SERVICE : AnKDQ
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

                .route("user-service", r -> r.path(CommonConstants.API_PREFIX + "/user-histories/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://auth-service"))
                // END AUTH-SERVICE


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
                .route("training-service", r -> r.path(CommonConstants.API_PREFIX + "/majors/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://training-service"))
                .route("training-service", r -> r.path(CommonConstants.API_PREFIX + "/mark-items/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://training-service"))
                .route("training-service", r -> r.path(CommonConstants.API_PREFIX + "/marks/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://training-service"))
                .route("training-service", r -> r.path(CommonConstants.API_PREFIX + "/grade-reports/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://training-service"))

                //START DOG-SERVICE
                .route("dog-service", r -> r.path(CommonConstants.API_PREFIX + "/dogs/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://dog-service"))
                .build();

                //END DOG-SERVICE
    }
    @PostConstruct
    public void init() {
        log.info("AuthenticationFilter bean loaded: {}", this);
    }
}