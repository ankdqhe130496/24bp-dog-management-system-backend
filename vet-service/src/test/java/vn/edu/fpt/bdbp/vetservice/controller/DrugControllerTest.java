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
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.entity.DrugType;
import vn.edu.fpt.bdbp.vetservice.service.DrugService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DrugController.class)
@Import(WebMvcMethodSecurityImport.class)
@AutoConfigureMockMvc(addFilters = false)
class DrugControllerTest {

    private static final String BASE = ApiConstants.API_PREFIX + "/drugs";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private DrugService drugService;

    @Test
    @WithMockUser(authorities = "DRUG_CREATE")
    void create_returnsOk() throws Exception {
        Drug d = Drug.builder()
                .code("RX1")
                .name("Med")
                .quantity(10)
                .type(DrugType.TREATMENT)
                .unit("v")
                .build();
        when(drugService.create(any(Drug.class))).thenReturn(d);

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(d)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DRUG_VIEW")
    void getAll_returnsOk() throws Exception {
        when(drugService.getAll()).thenReturn(List.of());

        mockMvc.perform(get(BASE))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DRUG_VIEW")
    void getById_returnsOk() throws Exception {
        Drug d = Drug.builder().id(1).code("RX").name("M").quantity(1).type(DrugType.TREATMENT).build();
        when(drugService.getById(1)).thenReturn(d);

        mockMvc.perform(get(BASE + "/1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DRUG_UPDATE")
    void update_returnsOk() throws Exception {
        Drug patch = Drug.builder().name("New").quantity(5).type(DrugType.VACCINE).unit("lọ").build();
        when(drugService.update(eq(1), any(Drug.class))).thenReturn(patch);

        mockMvc.perform(put(BASE + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(patch)))
                .andExpect(status().isOk());
    }
}
