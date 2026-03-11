package vn.edu.fpt.bdbp.authservice.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.common.util.ResponseCode;

import java.io.IOException;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class JwtAuthEntryPoint implements AuthenticationEntryPoint {
    /**
     *
     * @param request
     * @param response
     * @param authException
     * @throws IOException
     */
    @Override
    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException authException
    ) throws IOException {
        log.info("JwtAuthEntryPoint: " + request.toString());
        log.info("ENTRYPOINT URI = {}", request.getRequestURI());
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");

        ApiResponse<Void> body =
                ApiResponse.error(ResponseCode.UNAUTHORIZED, CommonConstants.MESSAGE_DATA_WRONG);

        new ObjectMapper().writeValue(response.getOutputStream(), body);
    }
}
