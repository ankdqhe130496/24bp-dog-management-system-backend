package vn.edu.fpt.bdbp.authservice.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.util.AuthServiceUtil;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.common.util.ResponseCode;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAccessDeniedHandler implements AccessDeniedHandler {

    private final ObjectMapper objectMapper;
    private final UserHistoryService historyLogService;
    private final MessageUtil messageUtil;

    @Override
    public void handle(
            HttpServletRequest request,
            HttpServletResponse response,
            AccessDeniedException accessDeniedException
    ) throws IOException {
        String username = AuthServiceUtil.getUsername(request);
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType(ConfigConstants.APPLICATION_JSON);
        historyLogService.log(username, "FORBIDDEN", request.getRequestURI(), false, accessDeniedException.getMessage());
        ApiResponse<Void> body =
                ApiResponse.error(ResponseCode.FORBIDDEN, messageUtil.getMessage(MessageConstants.MESSAGE_PERMISSIONS_DENIED));
        objectMapper.writeValue(response.getOutputStream(), body);
    }

    private String getUsername(HttpServletRequest request) {
        String user = request.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        return (user != null && !user.isBlank())
                ? user
                : ConfigConstants.ANONYMOUS;
    }
}