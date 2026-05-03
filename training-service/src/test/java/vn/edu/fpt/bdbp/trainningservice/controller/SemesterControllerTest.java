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
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.trainningservice.entity.*;
import vn.edu.fpt.bdbp.trainningservice.service.*;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class SemesterControllerTest {

    private MockMvc mockMvc;

    @Mock private SemesterService semesterService;
    @Mock private HistoryLogService historyClient;
    @Mock private SemesterSubjectService semesterSubjectService;
    @Mock private GradeService gradeService;
    @Mock private TimetableService timetableService;
    @Mock private MessageUtil messageUtil;

    @InjectMocks private SemesterController semesterController;

    private Semester semester;
    private Major major;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(semesterController).build();
        lenient().when(messageUtil.getMessage(anyString())).thenReturn("Success");

        semester = new Semester();
        semester.setId(1L);
        semester.setName("Test Semester");

        major = new Major();
        major.setId(1L);
        major.setName("Test Major");
    }

    @Test
    void create_Success() throws Exception {
        when(semesterService.create(anyString(), any(), any())).thenReturn(semester);
        String json = "{\"name\":\"Kỳ 1\",\"startDate\":\"2026-01-01\",\"endDate\":\"2026-05-01\"}";
        mockMvc.perform(post(ApiConstants.API_TRAINING_SEMESTER)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content(json))
                .andExpect(status().isOk());
    }

    @Test
    void getById_Success() throws Exception {
        when(semesterService.getById(1L)).thenReturn(semester);
        mockMvc.perform(get(ApiConstants.API_TRAINING_SEMESTER + "/1"))
                .andExpect(status().isOk());
    }

    @Test
    void getAll_Success() throws Exception {
        when(semesterService.getAll()).thenReturn(List.of(semester));
        mockMvc.perform(get(ApiConstants.API_TRAINING_SEMESTER))
                .andExpect(status().isOk());
    }

    @Test
    void getMajorsBySemester_Success() throws Exception {
        when(semesterSubjectService.getMajorsBySemesterId(1L)).thenReturn(List.of(major));
        mockMvc.perform(get(ApiConstants.API_TRAINING_SEMESTER + "/1/majors"))
                .andExpect(status().isOk());
    }

    @Test
    void addMajors_Success() throws Exception {
        mockMvc.perform(post(ApiConstants.API_TRAINING_SEMESTER + "/1/majors")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content("[1, 2]"))
                .andExpect(status().isOk());
    }

    @Test
    void addSubjects_Success() throws Exception {
        mockMvc.perform(post(ApiConstants.API_TRAINING_SEMESTER + "/1/majors/1/subjects")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content("[{\"id\":1, \"weight\":10}]"))
                .andExpect(status().isOk());
    }

    @Test
    void getSubjectsWithDogs_Success() throws Exception {
        when(gradeService.getSubjectsWithDogs(1L, 1L)).thenReturn(new ArrayList<>());
        mockMvc.perform(get(ApiConstants.API_TRAINING_SEMESTER + "/1/majors/1/subjects-dogs"))
                .andExpect(status().isOk());
    }

    @Test
    void addCommonSubjects_Success() throws Exception {
        mockMvc.perform(post(ApiConstants.API_TRAINING_SEMESTER + "/1/subjects")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content("[{\"id\":1, \"weight\":10}]"))
                .andExpect(status().isOk());
    }

    @Test
    void getTimetableBySemester_Success() throws Exception {
        TimetableEntry entry = new TimetableEntry();
        entry.setId(1L);
        entry.setDate(LocalDate.now());
        entry.setStartTime(LocalTime.of(8, 0));
        entry.setSlotIndex(1);
        entry.setSemester(semester);
        when(timetableService.getBySemester(1L)).thenReturn(List.of(entry));
        mockMvc.perform(get(ApiConstants.API_TRAINING_SEMESTER + "/1/timetable"))
                .andExpect(status().isOk());
    }

    @Test
    void createTimetable_Success() throws Exception {
        TimetableEntry entry = new TimetableEntry();
        entry.setId(1L);
        entry.setDate(LocalDate.now());
        entry.setSemester(semester);
        when(timetableService.create(anyLong(), any())).thenReturn(entry);
        String json = "{\"date\":\"2026-05-10\", \"slotIndex\":1}";
        mockMvc.perform(post(ApiConstants.API_TRAINING_SEMESTER + "/1/timetable")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content(json))
                .andExpect(status().isOk());
    }

    @Test
    void selectSyllabus_Success() throws Exception {
        mockMvc.perform(post(ApiConstants.API_TRAINING_SEMESTER + "/1/subjects/1/syllabuses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content("1"))
                .andExpect(status().isOk());
    }

    @Test
    void importScore_Success() throws Exception {
        MockMultipartFile file = new MockMultipartFile("file", "test.xlsx", MediaType.MULTIPART_FORM_DATA_VALUE, "content".getBytes());
        mockMvc.perform(multipart(ApiConstants.API_TRAINING_SEMESTER + "/1/subjects/1/components/1/import-score")
                        .file(file)
                        .header("X-Username", "admin"))
                .andExpect(status().isOk());
    }
}