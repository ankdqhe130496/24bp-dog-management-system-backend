package vn.edu.fpt.bdbp.authservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserHistoryController.class)
@AutoConfigureMockMvc(addFilters = false)
class UserHistoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private UserHistoryService userHistoryService;

    @MockitoBean
    private MessageUtil messageUtil;

    @Test
    void logHistory_Success() throws Exception {
        UserHistoryLogRequest request = new UserHistoryLogRequest();
        request.setUsername("admin");
        request.setAction("TEST_ACTION");
        request.setStatus(true);

        when(messageUtil.getMessage(any())).thenReturn("Success");

        mockMvc.perform(post(ApiConstants.API_USER_HISTORY+"/log")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        verify(userHistoryService).log(any(UserHistoryLogRequest.class));
    }

    @Test
    void getList_Success() throws Exception {
        when(userHistoryService.getList(anyInt(), anyInt())).thenReturn(Page.empty());

        mockMvc.perform(get(ApiConstants.API_USER_HISTORY)
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk());
    }
}