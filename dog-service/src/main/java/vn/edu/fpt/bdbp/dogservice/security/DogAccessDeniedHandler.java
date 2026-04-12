package vn.edu.fpt.bdbp.dogservice.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.util.ResponseCode;

import java.io.IOException;

/**
 * Khi access bị từ chối (403): trả JSON ApiResponse.error("FORBIDDEN", "Permission denied").
 */
@Component
public class DogAccessDeniedHandler implements AccessDeniedHandler {

    /** Trả 403 và body JSON ApiResponse với code FORBIDDEN. */
    @Override
    public void handle(jakarta.servlet.http.HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json");

        ApiResponse<Void> body =
                ApiResponse.error(ResponseCode.FORBIDDEN, CommonMessageConstants.MESSAGE_PERMISSIONS_DENIED);

        new ObjectMapper().writeValue(response.getOutputStream(), body);
    }
}
