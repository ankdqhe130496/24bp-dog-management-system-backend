package vn.edu.fpt.bdbp.authservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import vn.edu.fpt.bdbp.authservice.dto.AuthResponse;
import vn.edu.fpt.bdbp.authservice.dto.LoginRequest;
import vn.edu.fpt.bdbp.authservice.service.AuthService;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false) // Tắt security filters để test logic controller
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private AuthService authService;

    @MockitoBean
    private UserHistoryService userHistoryService;

    @MockitoBean
    private MessageUtil messageUtil;

    @Test
    void login_Success() throws Exception {
        LoginRequest loginRequest = new LoginRequest("admin", "password");
        AuthResponse authResponse = new AuthResponse("token-123");

        when(authService.login(any(LoginRequest.class))).thenReturn(authResponse.getToken());

        mockMvc.perform(post(ApiConstants.API_AUTH +"/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.token").value("token-123"));
    }

    @Test
    void logout_Success() throws Exception {
        mockMvc.perform(post(ApiConstants.API_AUTH + "/logout")
                        .header(ConfigConstants.AUTHORIZATION_KEY, "Bearer some-token"))
                .andExpect(status().isOk());

        verify(authService).logout(anyString());
        verify(userHistoryService).log(any(), anyString(), any(), anyBoolean(), any());
    }
}