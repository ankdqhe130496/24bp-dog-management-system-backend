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
import vn.edu.fpt.bdbp.vetservice.dto.MedicalRecordResponse;
import vn.edu.fpt.bdbp.vetservice.entity.HealthStatus;
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;
import vn.edu.fpt.bdbp.vetservice.service.MedicalRecordService;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MedicalRecordController.class)
@Import(WebMvcMethodSecurityImport.class)
@AutoConfigureMockMvc(addFilters = false)
class MedicalRecordControllerTest {

    private static final String BASE = ApiConstants.API_PREFIX + "/medical-records";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private MedicalRecordService medicalRecordService;

    private static MedicalRecordResponse sampleDto() {
        return MedicalRecordResponse.builder()
                .id(1)
                .code("HS1")
                .dogCode("DOG1")
                .currentHealthStatus(HealthStatus.KHỎE_MẠNH)
                .visits(Collections.emptyList())
                .totalVisits(0)
                .build();
    }

    @Test
    @WithMockUser(authorities = "MEDICAL_RECORD_VIEW")
    void getAll_returnsOk() throws Exception {
        when(medicalRecordService.getAll()).thenReturn(List.of(sampleDto()));

        mockMvc.perform(get(BASE))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "MEDICAL_RECORD_VIEW")
    void getById_returnsOk() throws Exception {
        when(medicalRecordService.getById(1)).thenReturn(sampleDto());

        mockMvc.perform(get(BASE + "/1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "MEDICAL_RECORD_VIEW")
    void getByCode_returnsOk() throws Exception {
        when(medicalRecordService.getByCode("HS1")).thenReturn(sampleDto());

        mockMvc.perform(get(BASE + "/search/HS1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "MEDICAL_RECORD_VIEW")
    void getByDogCode_returnsOk() throws Exception {
        when(medicalRecordService.getByDogCode("D1")).thenReturn(sampleDto());

        mockMvc.perform(get(BASE + "/dog/D1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "MEDICAL_RECORD_CREATE")
    void create_returnsOk() throws Exception {
        MedicalRecord mr = new MedicalRecord();
        mr.setCode("HS1");
        mr.setDogCode("D1");
        mr.setCurrentHealthStatus("KHỎE_MẠNH");
        when(medicalRecordService.create(any(MedicalRecord.class))).thenReturn(mr);

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(mr)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "MEDICAL_RECORD_UPDATE")
    void update_returnsOk() throws Exception {
        MedicalRecord patch = new MedicalRecord();
        patch.setCode("HS1");
        patch.setDogCode("D1");
        when(medicalRecordService.update(eq(1), any(MedicalRecord.class))).thenReturn(sampleDto());

        mockMvc.perform(put(BASE + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(patch)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "MEDICAL_RECORD_UPDATE")
    void patchStatus_returnsOk() throws Exception {
        mockMvc.perform(patch(BASE + "/1/status").param("status", "ĐANG_ĐIỀU_TRỊ"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "MEDICAL_RECORD_UPDATE")
    void patchStatus_returns400_whenServiceThrows() throws Exception {
        org.mockito.Mockito.doThrow(new RuntimeException("fail"))
                .when(medicalRecordService).updateStatus(eq(1), eq("X"));

        mockMvc.perform(patch(BASE + "/1/status").param("status", "X"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("BAD_REQUEST"));
    }
}
