package vn.edu.fpt.bdbp.trainningservice.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.trainningservice.service.GradeService;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.ArrayList;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class GradeControllerTest {

    private MockMvc mockMvc;
    @Mock private GradeService gradeService;
    @Mock private HistoryLogService historyLogService;
    @Mock private MessageUtil messageUtil;

    @InjectMocks private GradeController gradeController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(gradeController).build();
        lenient().when(messageUtil.getMessage(anyString())).thenReturn("Success");
    }

    @Test
    void createGrades_Success() throws Exception {
        mockMvc.perform(post(ApiConstants.API_TRAINING_GRADE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content("{\"dogs\":[{\"dogId\":1,\"dogCode\":\"D01\"}],\"majorId\":1,\"semesterId\":1}"))
                .andExpect(status().isOk());
    }

    @Test
    void getDetail_Success() throws Exception {
        when(gradeService.getDetailByGradeId(anyLong())).thenReturn(new ArrayList<>());
        mockMvc.perform(get(ApiConstants.API_TRAINING_GRADE + "/1"))
                .andExpect(status().isOk());
    }

    @Test
    void confirm_Success() throws Exception {
        mockMvc.perform(patch(ApiConstants.API_TRAINING_GRADE + "/1/confirm")
                        .header("X-Username", "admin"))
                .andExpect(status().isOk());
    }

    @Test
    void approve_Success() throws Exception {
        mockMvc.perform(patch(ApiConstants.API_TRAINING_GRADE + "/1/approve")
                        .header("X-Username", "admin"))
                .andExpect(status().isOk());
    }

    @Test
    void reject_Success() throws Exception {
        mockMvc.perform(patch(ApiConstants.API_TRAINING_GRADE + "/1/reject")
                        .header("X-Username", "admin"))
                .andExpect(status().isOk());
    }

    @Test
    void addScore_Success() throws Exception {
        mockMvc.perform(post(ApiConstants.API_TRAINING_GRADE + "/1/subjects/1/components/1/scores")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content("8.5"))
                .andExpect(status().isOk());
    }
}