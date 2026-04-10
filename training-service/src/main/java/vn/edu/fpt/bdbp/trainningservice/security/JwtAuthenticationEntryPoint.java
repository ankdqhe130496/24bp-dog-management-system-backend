package vn.edu.fpt.bdbp.trainningservice.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.util.ResponseCode;
import vn.edu.fpt.bdbp.trainningservice.client.UserHistoryClient;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.TrainingServiceUtil;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper;
    private final HistoryLogService historyLogService;

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException ex) throws IOException {

        String username = TrainingServiceUtil.getUsername(request);

        historyLogService.log(username,"UNAUTHORIZED", request.getRequestURI(),false, ex.getMessage());

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(ConfigConstants.APPLICATION_JSON);

        ApiResponse<Void> body = ApiResponse.error(ResponseCode.UNAUTHORIZED, MessageConstants.AUTH_UNAUTHORIZED );

        objectMapper.writeValue(response.getOutputStream(), body);
    }

}