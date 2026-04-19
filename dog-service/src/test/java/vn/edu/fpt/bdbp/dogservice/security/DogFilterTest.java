package vn.edu.fpt.bdbp.dogservice.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class DogFilterTest {

    private final DogFilter filter = new DogFilter();

    @AfterEach
    void clearSecurity() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void noAuthHeader_chainContinues_noAuthentication() throws ServletException, IOException {
        MockHttpServletRequest req = new MockHttpServletRequest();
        MockHttpServletResponse res = new MockHttpServletResponse();
        FilterChain chain = (r, response) -> { };
        filter.doFilterInternal(req, res, chain);
        assertNull(SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void withAuthoritiesAndUsername_setsAuthentication() throws ServletException, IOException {
        MockHttpServletRequest req = new MockHttpServletRequest();
        req.addHeader(ConfigConstants.HEADER_X_AUTHORITIES_KEY, "DOG_VIEW,DOG_CREATE");
        req.addHeader(ConfigConstants.HEADER_X_USERNAME_KEY, "gateway-user");
        MockHttpServletResponse res = new MockHttpServletResponse();
        FilterChain chain = (r, response) -> { };

        filter.doFilterInternal(req, res, chain);

        assertNotNull(SecurityContextHolder.getContext().getAuthentication());
        assertEquals("gateway-user", SecurityContextHolder.getContext().getAuthentication().getName());
        assertEquals(2, SecurityContextHolder.getContext().getAuthentication().getAuthorities().size());
    }

    @Test
    void authoritiesWithoutUsername_doesNotSetAuth() throws ServletException, IOException {
        MockHttpServletRequest req = new MockHttpServletRequest();
        req.addHeader(ConfigConstants.HEADER_X_AUTHORITIES_KEY, "DOG_VIEW");
        MockHttpServletResponse res = new MockHttpServletResponse();
        FilterChain chain = (r, response) -> { };

        filter.doFilterInternal(req, res, chain);

        assertNull(SecurityContextHolder.getContext().getAuthentication());
    }
}
