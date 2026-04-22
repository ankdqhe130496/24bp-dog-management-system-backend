package vn.edu.fpt.bdbp.trainningservice.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.trainningservice.dto.ClassRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.ClassEntity;
import vn.edu.fpt.bdbp.trainningservice.service.ClassService;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ClassControllerTest {

    private MockMvc mockMvc;

    @Mock private ClassService classService;
    @InjectMocks private ClassController classController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(classController).build();
    }

    @Test
    void createClass_Success() throws Exception {
        ClassEntity entity = new ClassEntity();
        entity.setId(1L);
        when(classService.createClass(any(ClassRequest.class), anyString())).thenReturn(entity);

        String json = """
                {
                  "classCode": "K9-2026-01",
                  "name": "Lớp K9 Cơ Bản",
                  "semesterId": 1,
                  "majorId": 1
                }
                """;

        mockMvc.perform(post(ApiConstants.API_TRAINING_CLASS)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "trainer1")
                        .content(json))
                .andExpect(status().isOk());
    }

    @Test
    void assignStudents_Success() throws Exception {
        doNothing().when(classService).assignStudents(anyLong(), anyList(), anyString());

        mockMvc.perform(post(ApiConstants.API_TRAINING_CLASS + "/1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "trainer1")
                        .content("[\"DOG001\",\"DOG002\"]"))
                .andExpect(status().isOk());
    }

    @Test
    void transferStudent_Success() throws Exception {
        doNothing().when(classService).transferStudent(anyString(), anyLong(), anyLong(), anyString());

        mockMvc.perform(post(ApiConstants.API_TRAINING_CLASS + "/transfer")
                        .param("dogCode", "DOG001")
                        .param("fromClassId", "1")
                        .param("toClassId", "2")
                        .header("X-Username", "trainer1"))
                .andExpect(status().isOk());
    }

    @Test
    void addTimetableToMultipleClasses_Success() throws Exception {
        doNothing().when(classService).addTimetableToClasses(any(), any(), anyString());

        mockMvc.perform(post(ApiConstants.API_TRAINING_CLASS + "/timetable/batch")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "trainer1")
                        .content("""
                                {"classDetails": []}
                                """))
                .andExpect(status().isOk());
    }
}