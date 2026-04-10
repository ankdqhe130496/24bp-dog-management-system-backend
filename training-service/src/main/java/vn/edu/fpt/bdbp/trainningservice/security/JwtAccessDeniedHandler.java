package vn.edu.fpt.bdbp.trainningservice.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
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
public class JwtAccessDeniedHandler implements AccessDeniedHandler {

    private final ObjectMapper objectMapper;
    private final HistoryLogService historyLogService;

    @Override
    public void handle(
            HttpServletRequest request,
            HttpServletResponse response,
            AccessDeniedException accessDeniedException
    ) throws IOException {
        String username = TrainingServiceUtil.getUsername(request);
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType(ConfigConstants.APPLICATION_JSON);
        historyLogService.log(username, "FORBIDDEN", request.getRequestURI(), false, accessDeniedException.getMessage());
        ApiResponse<Void> body =
                ApiResponse.error(ResponseCode.FORBIDDEN, MessageConstants.MESSAGE_PERMISSIONS_DENIED);
        objectMapper.writeValue(response.getOutputStream(), body);
    }

    private String getUsername(HttpServletRequest request) {
        String user = request.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        return (user != null && !user.isBlank())
                ? user
                : ConfigConstants.ANONYMOUS;
    }
}