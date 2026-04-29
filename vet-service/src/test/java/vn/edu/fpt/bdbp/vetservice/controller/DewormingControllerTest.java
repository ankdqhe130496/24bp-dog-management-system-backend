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
import vn.edu.fpt.bdbp.vetservice.entity.Deworming;
import vn.edu.fpt.bdbp.vetservice.service.DewormingService;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DewormingController.class)
@Import(WebMvcMethodSecurityImport.class)
@AutoConfigureMockMvc(addFilters = false)
class DewormingControllerTest {

    private static final String BASE = ApiConstants.API_PREFIX + "/dewormings";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private DewormingService dewormingService;

    @Test
    @WithMockUser(authorities = "DEWORMING_CREATE")
    void create_returnsOk() throws Exception {
        Deworming d = Deworming.builder()
                .dogCode("D1")
                .dewormingDate(LocalDate.now())
                .build();
        when(dewormingService.create(any(Deworming.class))).thenReturn(d);

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(d)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DEWORMING_VIEW")
    void getAll_returnsOk() throws Exception {
        when(dewormingService.getAll()).thenReturn(List.of());

        mockMvc.perform(get(BASE))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DEWORMING_VIEW")
    void getByDogCode_returnsOk() throws Exception {
        when(dewormingService.getByDogCode("D1")).thenReturn(List.of());

        mockMvc.perform(get(BASE + "/dog/D1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DEWORMING_VIEW")
    void getById_returnsOk() throws Exception {
        Deworming d = new Deworming();
        d.setId(1);
        when(dewormingService.getById(1)).thenReturn(d);

        mockMvc.perform(get(BASE + "/1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DEWORMING_UPDATE")
    void update_returnsOk() throws Exception {
        Deworming patch = new Deworming();
        patch.setDogCode("D1");
        patch.setDewormingDate(LocalDate.now());
        when(dewormingService.update(eq(1), any(Deworming.class))).thenReturn(patch);

        mockMvc.perform(put(BASE + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(patch)))
                .andExpect(status().isOk());
    }
}
