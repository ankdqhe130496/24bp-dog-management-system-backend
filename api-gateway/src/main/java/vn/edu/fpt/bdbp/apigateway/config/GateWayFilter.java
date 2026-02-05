package vn.edu.fpt.bdbp.apigateway.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import vn.edu.fpt.bdbp.apigateway.service.JwtService;
import vn.edu.fpt.bdbp.apigateway.service.RedisTokenService;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RefreshScope
@Component
@Slf4j
@RequiredArgsConstructor
public class GateWayFilter implements GatewayFilter {

    private final RouterValidator routerValidator;
    private final JwtService jwtService;
    private final RedisTokenService redisTokenService;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        log.info("AuthenticationFilter filter" );
        ServerHttpRequest request = exchange.getRequest();
        log.info("request :" + request.getPath() );
        log.info(routerValidator.isSecured.test(request) ? "openapi":"filter");
        if (routerValidator.isSecured.test(request)) {

            if (this.isAuthMissing(request)){
                log.info("Authorization header is missing in request");
                return this.onError(exchange, "Authorization header is missing in request", HttpStatus.UNAUTHORIZED);
            }


            final String token = this.getAuthHeader(request).substring(7);
            log.info("token :" + token );
            if (jwtService.isInvalid(token)){
                log.info("Authorization header is invalid");
                return this.onError(exchange, "Authorization header is invalid", HttpStatus.UNAUTHORIZED);
            }
            if (redisTokenService.isTokenRevoked(token)) {

                return this.onError(exchange, "Authorization header is invalid", HttpStatus.UNAUTHORIZED);
            }

            exchange = populateRequestWithHeaders(exchange, token);
            log.info(exchange.getRequest().getHeaders().toString());
        }
        return chain.filter(exchange);
    }


    /*PRIVATE*/

    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus) {
            ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(httpStatus);
        return response.setComplete();
    }

    private String getAuthHeader(ServerHttpRequest request) {
        return request.getHeaders().getOrEmpty("Authorization").get(0);
    }

    private boolean isAuthMissing(ServerHttpRequest request) {
        return !request.getHeaders().containsKey("Authorization");
    }

    private ServerWebExchange populateRequestWithHeaders(ServerWebExchange exchange, String token) {
        log.info("populateRequestWithHeaders");

        Claims claims = jwtService.extractAllClaims(token);
        List<String> authorities = claims.get("authorities", List.class);

        String authorityHeader = String.join(",", authorities);


        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                .header("X-Username", claims.get("username", String.class))
                .header("X-Authorities", authorityHeader)
                .build();

        return exchange.mutate()
                .request(mutatedRequest)
                .build();
    }


}