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
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.entity.TimetableEntry;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.TimetableService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class TimetableControllerTest {

    private MockMvc mockMvc;

    @Mock private TimetableService timetableService;
    @Mock private HistoryLogService historyLogService;
    @Mock private MessageUtil messageUtil;

    @InjectMocks private TimetableController timetableController;

    private TimetableEntry timetableEntry;
    private Semester semester;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(timetableController).build();
        lenient().when(messageUtil.getMessage(anyString())).thenReturn("Success Message");

        semester = new Semester();
        semester.setId(1L);

        timetableEntry = new TimetableEntry();
        timetableEntry.setId(1L);
        timetableEntry.setSemester(semester);
        timetableEntry.setDate(LocalDate.now());
        timetableEntry.setClasses(new ArrayList<>());
    }

    @Test
    void update_Success() throws Exception {
        when(timetableService.update(anyLong(), any(TimetableRequest.class))).thenReturn(timetableEntry);

        mockMvc.perform(put(ApiConstants.API_TRAINING_TIMETABLE + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content("{\"subjectName\": \"Training\", \"slotIndex\": 1}"))
                .andExpect(status().isOk());
    }

    @Test
    void delete_Success() throws Exception {
        mockMvc.perform(delete(ApiConstants.API_TRAINING_TIMETABLE + "/1")
                        .header("X-Username", "admin"))
                .andExpect(status().isOk());
    }

    @Test
    void getBySemester_Success() throws Exception {
        when(timetableService.getBySemester(anyLong())).thenReturn(List.of(timetableEntry));

        mockMvc.perform(get(ApiConstants.API_TRAINING_TIMETABLE + "/semester/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").isArray());
    }
}