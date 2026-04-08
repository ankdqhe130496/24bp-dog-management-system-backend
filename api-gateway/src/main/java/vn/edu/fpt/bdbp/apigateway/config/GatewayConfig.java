package vn.edu.fpt.bdbp.apigateway.config;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.cloud.netflix.hystrix.EnableHystrix;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.MessageConstants;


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
        log.info(RouterValidator.class.getName());
        return builder.routes()
                .route("unit-service", r -> r.path(ApiConstants.API_UNIT + "/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://unit-service"))

                // AUTH-SERVICE : AnKDQ
                .route("auth-service", r -> r.path(ApiConstants.API_AUTH + "/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://auth-service"))

                .route("user-service", r -> r.path(ApiConstants.API_USER + "/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://auth-service"))

                // END AUTH-SERVICE

                .route("training-service", r -> r.path(ApiConstants.API_TRAINING + "/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://training-service"))

                // VET-SERVICE
                .route("vet-service", r -> r.path(ApiConstants.API_PREFIX + "/drugs/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                .route("vet-service", r -> r.path(ApiConstants.API_PREFIX + "/medical-records/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                .route("vet-service", r -> r.path(ApiConstants.API_PREFIX + "/dewormings/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                .route("vet-service", r -> r.path(ApiConstants.API_PREFIX + "/visits/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                .route("vet-service", r -> r.path(ApiConstants.API_PREFIX + "/vaccinations/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                .route("vet-service", r -> r.path(ApiConstants.API_PREFIX + "/appointments/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))
                .route("vet-service", r -> r.path(ApiConstants.API_PREFIX + "/disease-dictionary/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vet-service"))

                // END VET-SERVICE

                //START DOG-SERVICE
                .route("dog-service", r -> r.path(MessageConstants.API_PREFIX + "/dogs/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://dog-service"))
                //END DOG-SERVICE


                .route("notification-service", r -> r.path(MessageConstants.API_PREFIX + "/notifications/**")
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