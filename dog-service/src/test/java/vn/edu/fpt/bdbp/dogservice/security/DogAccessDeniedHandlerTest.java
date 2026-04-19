package vn.edu.fpt.bdbp.dogservice.security;

import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.access.AccessDeniedException;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class DogAccessDeniedHandlerTest {

    private final DogAccessDeniedHandler handler = new DogAccessDeniedHandler();

    @Test
    void handle_writes403Json() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();

        handler.handle(request, response, new AccessDeniedException("denied"));

        assertEquals(HttpServletResponse.SC_FORBIDDEN, response.getStatus());
        assertTrue(response.getContentType().contains("json"));

        String json = response.getContentAsString(StandardCharsets.UTF_8);
        assertTrue(json.contains("FORBIDDEN"), json);
        assertTrue(json.contains("false") || json.contains("\"success\":false"), json);
    }
}
