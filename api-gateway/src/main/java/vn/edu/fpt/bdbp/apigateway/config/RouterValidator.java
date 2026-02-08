package vn.edu.fpt.bdbp.apigateway.config;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;

import java.util.List;
import java.util.function.Predicate;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
@Component
public class RouterValidator {

    public static final List<String> openApiEndpoints = List.of(
            CommonConstants.API_PREFIX + "/auth/login"
    );

    public Predicate<ServerHttpRequest> isSecured =
            request -> openApiEndpoints
                    .stream()
                    .noneMatch(uri -> request.getURI().getPath().contains(uri));
}