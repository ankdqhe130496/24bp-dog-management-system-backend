package vn.edu.fpt.bdbp.vetservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.vetservice.config.WebMvcMethodSecurityImport;
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;
import vn.edu.fpt.bdbp.vetservice.entity.Visit;
import vn.edu.fpt.bdbp.vetservice.service.VisitService;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(VisitController.class)
@Import(WebMvcMethodSecurityImport.class)
@AutoConfigureMockMvc(addFilters = false)
class VisitControllerTest {

    private static final String BASE = ApiConstants.API_PREFIX + "/visits";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private VisitService visitService;

    @Test
    @WithMockUser(authorities = "VISIT_VIEW")
    void getAll_returnsOk() throws Exception {
        when(visitService.getAll()).thenReturn(List.of());

        mockMvc.perform(get(BASE))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").exists());
    }

    @Test
    @WithMockUser(authorities = "VISIT_VIEW")
    void getById_returnsOk() throws Exception {
        Visit v = new Visit();
        v.setId(1);
        when(visitService.getById(1)).thenReturn(v);

        mockMvc.perform(get(BASE + "/1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "VISIT_CREATE")
    void create_returnsOk() throws Exception {
        MedicalRecord mr = new MedicalRecord();
        mr.setId(1);
        Visit body = new Visit();
        body.setMedicalRecord(mr);
        body.setVeterinarian("Dr");
        Visit saved = new Visit();
        saved.setId(1);
        when(visitService.create(any(Visit.class))).thenReturn(saved);

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "VISIT_CREATE")
    void create_returns400_whenServiceThrows() throws Exception {
        MedicalRecord mr = new MedicalRecord();
        mr.setId(1);
        Visit body = new Visit();
        body.setMedicalRecord(mr);
        body.setVeterinarian("Dr");
        when(visitService.create(any(Visit.class))).thenThrow(new RuntimeException("lỗi nghiệp vụ"));

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("BAD_REQUEST"));
    }

    @Test
    @WithMockUser(authorities = "VISIT_UPDATE")
    void update_returnsOk() throws Exception {
        Visit body = new Visit();
        body.setVeterinarian("Dr2");
        when(visitService.update(eq(1), any(Visit.class))).thenReturn(body);

        mockMvc.perform(put(BASE + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "VISIT_DELETE")
    void delete_returnsOk() throws Exception {
        mockMvc.perform(delete(BASE + "/1"))
                .andExpect(status().isOk());
    }
}
