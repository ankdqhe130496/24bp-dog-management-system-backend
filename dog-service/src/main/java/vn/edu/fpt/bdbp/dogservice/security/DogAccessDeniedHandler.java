package vn.edu.fpt.bdbp.dogservice.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;

import java.io.IOException;

@Component
public class DogAccessDeniedHandler implements AccessDeniedHandler {
    @Override
    public void handle(jakarta.servlet.http.HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json");

        ApiResponse<Void> body =
                ApiResponse.error("FORBIDDEN", "Permission denied");

        new ObjectMapper().writeValue(response.getOutputStream(), body);
    }
}
