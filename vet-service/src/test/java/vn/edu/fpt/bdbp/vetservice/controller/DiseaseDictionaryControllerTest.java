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
import vn.edu.fpt.bdbp.vetservice.entity.DiseaseDictionary;
import vn.edu.fpt.bdbp.vetservice.service.DiseaseDictionaryService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DiseaseDictionaryController.class)
@Import(WebMvcMethodSecurityImport.class)
@AutoConfigureMockMvc(addFilters = false)
class DiseaseDictionaryControllerTest {

    private static final String BASE = ApiConstants.API_PREFIX + "/disease-dictionary";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private DiseaseDictionaryService diseaseDictionaryService;

    @Test
    @WithMockUser(authorities = "DISEASE_DICTIONARY_CREATE")
    void create_returnsOk() throws Exception {
        DiseaseDictionary d = new DiseaseDictionary();
        d.setDiseaseCode("P001");
        d.setDiseaseName("Parvo");
        when(diseaseDictionaryService.create(any(DiseaseDictionary.class))).thenReturn(d);

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(d)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DISEASE_DICTIONARY_VIEW")
    void getAll_returnsOk() throws Exception {
        when(diseaseDictionaryService.getAll()).thenReturn(List.of());

        mockMvc.perform(get(BASE))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DISEASE_DICTIONARY_VIEW")
    void getById_returnsOk() throws Exception {
        DiseaseDictionary d = new DiseaseDictionary();
        d.setId(1);
        d.setDiseaseName("Flu");
        when(diseaseDictionaryService.getById(1)).thenReturn(d);

        mockMvc.perform(get(BASE + "/1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DISEASE_DICTIONARY_UPDATE")
    void update_returnsOk() throws Exception {
        DiseaseDictionary patch = new DiseaseDictionary();
        patch.setDiseaseName("Updated");
        when(diseaseDictionaryService.update(eq(1), any(DiseaseDictionary.class))).thenReturn(patch);

        mockMvc.perform(put(BASE + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(patch)))
                .andExpect(status().isOk());
    }
}
