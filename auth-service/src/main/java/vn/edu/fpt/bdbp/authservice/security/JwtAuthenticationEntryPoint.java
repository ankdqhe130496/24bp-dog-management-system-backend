package vn.edu.fpt.bdbp.authservice.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.util.AuthServiceUtil;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.util.ResponseCode;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper;
    private final UserHistoryService historyLogService;
    private final MessageUtil messageUtil;

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException ex) throws IOException {
            String username = AuthServiceUtil.getUsername(request);

            historyLogService.log(username, "UNAUTHORIZED", request.getRequestURI(), false, ex.getMessage());

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType(ConfigConstants.APPLICATION_JSON);

            ApiResponse<Void> body = ApiResponse.error(ResponseCode.UNAUTHORIZED, messageUtil.getMessage(CommonMessageConstants.AUTH_UNAUTHORIZED));

            objectMapper.writeValue(response.getOutputStream(), body);
    }

}