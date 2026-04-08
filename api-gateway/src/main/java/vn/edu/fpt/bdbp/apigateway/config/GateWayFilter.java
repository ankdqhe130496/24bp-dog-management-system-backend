package vn.edu.fpt.bdbp.apigateway.config;

import io.jsonwebtoken.Claims;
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
import vn.edu.fpt.bdbp.apigateway.util.MessageConstants;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;

import java.util.List;

/**
 *
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 16/03/2026
 *
 *
 * GatewayFilter
 *  *
 */
@RefreshScope
@Component
@Slf4j
@RequiredArgsConstructor
public class GateWayFilter implements GatewayFilter {

    private final RouterValidator routerValidator;
    private final JwtService jwtService;
    private final RedisTokenService redisTokenService;

    /**
     * Filter

     * kiểm tra token
     *
     * @param exchange
     * @param chain
     * @return
     *
     */
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        log.info("GateWayFilter START" );
        ServerHttpRequest request = exchange.getRequest();
        log.info("request :" + request.getPath());
        log.info(routerValidator.isSecured.test(request) ? "open api":"secure api");
        if (routerValidator.isSecured.test(request)) {

            if (this.isAuthMissing(request)){
                log.info(MessageConstants.HEADER_MISSING);
                return this.onError(exchange, MessageConstants.HEADER_MISSING, HttpStatus.UNAUTHORIZED);
            }


            final String token = this.getAuthHeader(request).substring(7);
            log.info("token :" + token );
            if (jwtService.isInvalid(token)){
                log.info(MessageConstants.TOKEN_INVALID);
                return this.onError(exchange, MessageConstants.TOKEN_INVALID, HttpStatus.UNAUTHORIZED);
            }
            if (redisTokenService.isTokenRevoked(token)) {
                log.info(MessageConstants.REDIS_TOKEN_INVALID);
                return this.onError(exchange, MessageConstants.REDIS_TOKEN_INVALID, HttpStatus.UNAUTHORIZED);
            }

            exchange = populateRequestWithHeaders(exchange, token);
            log.info(exchange.getRequest().getHeaders().toString());
        }
        log.info("GateWayFilter END" );
        return chain.filter(exchange);
    }


    /*PRIVATE*/

    /**
     * OnError

     * Xử lý lỗi
     *
     * @param exchange
     * @param err
     * @param httpStatus
     * @return
     *
     */
    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus) {
            ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(httpStatus);
        return response.setComplete();
    }

    /**
     *
     * @param request
     * @return
     */
    private String getAuthHeader(ServerHttpRequest request) {
        return request.getHeaders().getOrEmpty("Authorization").get(0);
    }

    /**
     *
     * @param request
     * @return
     */
    private boolean isAuthMissing(ServerHttpRequest request) {
        return !request.getHeaders().containsKey("Authorization");
    }

    /**
     * ServerWebExchange

     * Xử lý lại header gửi cho service
     *
     * @param exchange
     * @param token
     * @return
     */
    private ServerWebExchange populateRequestWithHeaders(ServerWebExchange exchange, String token) {
        log.info("populateRequestWithHeaders");

        Claims claims = jwtService.extractAllClaims(token);
        List<String> authorities = claims.get(ConfigConstants.AUTHORITIES_KEY, List.class);

        String authorityHeader = String.join(",", authorities);


        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                .header(ConfigConstants.HEADER_X_USERNAME_KEY, claims.get(ConfigConstants.USERNAME_KEY, String.class))
                .header(ConfigConstants.HEADER_X_USERNAME_KEY, claims.get(ConfigConstants.USERNAME_KEY, String.class))
                .header(ConfigConstants.HEADER_X_AUTHORITIES_KEY, authorityHeader)
                .build();

        return exchange.mutate()
                .request(mutatedRequest)
                .build();
    }


}