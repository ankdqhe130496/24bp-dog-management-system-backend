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
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import vn.edu.fpt.bdbp.trainningservice.repository.MajorSubjectTemplateRepository;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.MajorService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.ArrayList;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class MajorControllerTest {

    private MockMvc mockMvc;
    @Mock private MajorService service;
    @Mock private HistoryLogService historyClient;
    @Mock private MessageUtil messageUtil;
    @Mock private MajorSubjectTemplateRepository templateRepository;

    @InjectMocks private MajorController majorController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(majorController).build();
        lenient().when(messageUtil.getMessage(anyString())).thenReturn("Success");
    }

    @Test
    void create_Success() throws Exception {
        when(service.create(anyString())).thenReturn(new Major());
        mockMvc.perform(post(ApiConstants.API_TRAINING_MAJOR)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content("{\"name\": \"Major Name\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void update_Success() throws Exception {
        when(service.update(anyLong(), anyString())).thenReturn(new Major());
        mockMvc.perform(put(ApiConstants.API_TRAINING_MAJOR + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content("{\"name\": \"Updated Major\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void getTemplateSubjects_Success() throws Exception {
        when(templateRepository.findByMajorId(anyLong())).thenReturn(new ArrayList<>());
        mockMvc.perform(get(ApiConstants.API_TRAINING_MAJOR + "/1/subjects"))
                .andExpect(status().isOk());
    }
}