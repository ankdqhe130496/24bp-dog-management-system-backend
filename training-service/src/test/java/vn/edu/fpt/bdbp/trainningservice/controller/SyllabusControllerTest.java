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
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.SyllabusService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.lenient;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class SyllabusControllerTest {

    private MockMvc mockMvc;

    @Mock private SyllabusService syllabusService;
    @Mock private HistoryLogService userHistoryClient;
    @Mock private MessageUtil messageUtil;

    @InjectMocks private SyllabusController syllabusController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(syllabusController).build();
        lenient().when(messageUtil.getMessage(anyString())).thenReturn("Success Message");
    }

    @Test
    void create_Success() throws Exception {
        String json = "{\"title\":\"Syllabus Test\",\"subjectId\":1}";
        mockMvc.perform(post(ApiConstants.API_TRAINING_SYLLABUS)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content(json))
                .andExpect(status().isOk());
    }

    @Test
    void update_Success() throws Exception {
        String json = "{\"title\":\"Updated Syllabus\",\"subjectId\":1}";
        mockMvc.perform(put(ApiConstants.API_TRAINING_SYLLABUS + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content(json))
                .andExpect(status().isOk());
    }

    @Test
    void delete_Success() throws Exception {
        mockMvc.perform(delete(ApiConstants.API_TRAINING_SYLLABUS + "/1")
                        .header("X-Username", "admin"))
                .andExpect(status().isOk());
    }

    @Test
    void activate_Success() throws Exception {
        mockMvc.perform(patch(ApiConstants.API_TRAINING_SYLLABUS + "/1/activate")
                        .header("X-Username", "admin"))
                .andExpect(status().isOk());
    }
}