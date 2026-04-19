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
import vn.edu.fpt.bdbp.vetservice.entity.Vaccination;
import vn.edu.fpt.bdbp.vetservice.service.VaccinationService;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(VaccinationController.class)
@Import(WebMvcMethodSecurityImport.class)
@AutoConfigureMockMvc(addFilters = false)
class VaccinationControllerTest {

    private static final String BASE = ApiConstants.API_PREFIX + "/vaccinations";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private VaccinationService vaccinationService;

    @Test
    @WithMockUser(authorities = "VACCINATION_CREATE")
    void create_returnsOk() throws Exception {
        Vaccination v = new Vaccination();
        v.setDogCode("D1");
        v.setVaccinationDate(LocalDate.now());
        when(vaccinationService.create(any(Vaccination.class))).thenReturn(v);

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(v)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "VACCINATION_VIEW")
    void getAll_returnsOk() throws Exception {
        when(vaccinationService.getAll()).thenReturn(List.of());

        mockMvc.perform(get(BASE))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "VACCINATION_VIEW")
    void getByDogCode_returnsOk() throws Exception {
        when(vaccinationService.getByDogCode("D1")).thenReturn(List.of());

        mockMvc.perform(get(BASE + "/dog/D1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "VACCINATION_VIEW")
    void getById_returnsOk() throws Exception {
        Vaccination v = new Vaccination();
        v.setId(1);
        when(vaccinationService.getById(1)).thenReturn(v);

        mockMvc.perform(get(BASE + "/1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "VACCINATION_UPDATE")
    void update_returnsOk() throws Exception {
        Vaccination patch = new Vaccination();
        patch.setDogCode("D1");
        patch.setVaccinationDate(LocalDate.now());
        when(vaccinationService.update(eq(1), any(Vaccination.class))).thenReturn(patch);

        mockMvc.perform(put(BASE + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(patch)))
                .andExpect(status().isOk());
    }
}
