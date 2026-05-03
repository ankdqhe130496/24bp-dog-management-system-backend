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
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.SubjectService;
import vn.edu.fpt.bdbp.trainningservice.service.SyllabusService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.ArrayList;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class SubjectControllerTest {

    private MockMvc mockMvc;
    @Mock private SubjectService subjectService;
    @Mock private HistoryLogService historyLogService;
    @Mock private SyllabusService syllabusService;
    @Mock private MessageUtil messageUtil;

    @InjectMocks private SubjectController subjectController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(subjectController).build();
        lenient().when(messageUtil.getMessage(anyString())).thenReturn("Success");
    }

    @Test
    void create_Success() throws Exception {
        Subject s = new Subject();
        s.setSyllabuses(new ArrayList<>());
        when(subjectService.create(any())).thenReturn(s);

        mockMvc.perform(post(ApiConstants.API_TRAINING_SUBJECT)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content("{\"name\": \"K9 Obedience\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void update_Success() throws Exception {
        Subject s = new Subject();
        s.setSyllabuses(new ArrayList<>());
        when(subjectService.update(anyLong(), any())).thenReturn(s);

        mockMvc.perform(put(ApiConstants.API_TRAINING_SUBJECT + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content("{\"name\": \"Updated Name\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void delete_Success() throws Exception {
        mockMvc.perform(delete(ApiConstants.API_TRAINING_SUBJECT + "/1")
                        .header("X-Username", "admin"))
                .andExpect(status().isOk());
    }

    @Test
    void getSyllabuses_Success() throws Exception {
        when(syllabusService.getBySubjectId(anyLong())).thenReturn(new ArrayList<>());
        mockMvc.perform(get(ApiConstants.API_TRAINING_SUBJECT + "/1/syllabuses"))
                .andExpect(status().isOk());
    }
}