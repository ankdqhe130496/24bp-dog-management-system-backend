package vn.edu.fpt.bdbp.vetservice.security;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.access.AccessDeniedException;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class VetAccessDeniedHandlerTest {

    @Test
    void handle_writesForbiddenJson() throws IOException {
        VetAccessDeniedHandler handler = new VetAccessDeniedHandler();
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();

        handler.handle(request, response, new AccessDeniedException("denied"));

        assertEquals(403, response.getStatus());
        assertEquals("application/json", response.getContentType());
        assertFalse(response.getContentAsString().isBlank());
    }
}
