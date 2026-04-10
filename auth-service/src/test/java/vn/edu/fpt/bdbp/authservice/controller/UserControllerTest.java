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
import vn.edu.fpt.bdbp.authservice.dto.DashboardResponse;
import vn.edu.fpt.bdbp.authservice.dto.UpdateUserRequest;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.service.UserService;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = false)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private UserHistoryService userHistoryService;

    @MockitoBean
    private MessageUtil messageUtil;

    @Test
    void getDashboard_ShouldReturnOk() throws Exception {
        when(userService.getDashboard()).thenReturn(new DashboardResponse());

        mockMvc.perform(get(ApiConstants.API_USER + "/stats"))
                .andExpect(status().isOk());
    }

    @Test
    void getAllUsers_ShouldReturnOk() throws Exception {
        when(userService.getAllUsers(anyInt(), anyInt())).thenReturn(Page.empty());

        mockMvc.perform(get(ApiConstants.API_USER )
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk());
    }

    // --- TEST TRƯỜNG HỢP THÀNH CÔNG ---
    @Test
    void updateUserStatus_ValidRequest_ShouldReturnOk() throws Exception {
        UpdateUserRequest request = new UpdateUserRequest();
        request.setFullName("Nguyen Van A");
        request.setPhone("0987654321");
        request.setEnabled(true);
        request.setUnitId(1L);
        request.setRoleId(1L);

        mockMvc.perform(patch(ApiConstants.API_USER + "/{id}/status", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    // --- TEST TRƯỜNG HỢP VALIDATION THẤT BẠI ---

    @Test
    void updateUserStatus_EmptyFullName_ShouldReturnBadRequest() throws Exception {
        UpdateUserRequest request = new UpdateUserRequest();
        request.setFullName(""); // Vi phạm @NotBlank
        request.setPhone("0987654321");
        request.setUnitId(1L);
        request.setRoleId(1L);

        mockMvc.perform(patch(ApiConstants.API_USER + "/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest()); // Trả về 400 do validation fail
    }

    @Test
    void updateUserStatus_InvalidPhone_ShouldReturnBadRequest() throws Exception {
        UpdateUserRequest request = new UpdateUserRequest();
        request.setFullName("Nguyen Van A");
        request.setPhone("123"); // Vi phạm @Pattern (sai định dạng số điện thoại VN)
        request.setUnitId(1L);
        request.setRoleId(1L);

        mockMvc.perform(patch(ApiConstants.API_USER + "/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateUserStatus_NullIds_ShouldReturnBadRequest() throws Exception {
        UpdateUserRequest request = new UpdateUserRequest();
        request.setFullName("Nguyen Van A");
        request.setPhone("0987654321");
        request.setUnitId(null); // Vi phạm @NotNull
        request.setRoleId(0L);   // Vi phạm @Min(1)

        mockMvc.perform(patch(ApiConstants.API_USER + "/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}