package vn.edu.fpt.bdbp.trainningservice.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.util.ResponseCode;

import java.io.IOException;

@Component
public class TrainingAccessDeniedHandler implements AccessDeniedHandler {

    @Override
    public void handle(
            HttpServletRequest request,
            HttpServletResponse response,
            AccessDeniedException accessDeniedException
    ) throws IOException {

        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType(ConfigConstants.APPLICATION_JSON);

        ApiResponse<Void> body =
                ApiResponse.error(ResponseCode.FORBIDDEN, CommonMessageConstants.MESSAGE_PERMISSIONS_DENIED);

        new ObjectMapper().writeValue(response.getOutputStream(), body);
    }
}