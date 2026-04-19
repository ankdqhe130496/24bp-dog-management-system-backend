package vn.edu.fpt.bdbp.dogservice.controller;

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
import vn.edu.fpt.bdbp.dogservice.config.WebMvcMethodSecurityImport;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.DogCriteriaService;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DogCriteriaController.class)
@Import(WebMvcMethodSecurityImport.class)
@AutoConfigureMockMvc(addFilters = false)
class DogCriteriaControllerTest {

    private static final String BASE = ApiConstants.API_PREFIX + "/dogs/D1/criteria";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private DogCriteriaService dogCriteriaService;

    @Test
    @WithMockUser(authorities = "DOG_CRITERIA_VIEW")
    void getCriteria_returnsOk() throws Exception {
        when(dogCriteriaService.getCriteriaByDogCode("D1")).thenReturn(Collections.emptyList());

        mockMvc.perform(get(BASE).param("page", "0").param("size", "10"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DOG_CRITERIA_CREATE")
    void addCriteria_returnsCreated() throws Exception {
        DogCriteriaCreateDto dto = new DogCriteriaCreateDto(1L, 3);
        when(dogCriteriaService.addCriteriaToDog(eq("D1"), any())).thenReturn(new DogCriteriaResponseDto());

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(authorities = "DOG_CRITERIA_DELETE")
    void removeCriteria_returnsOk() throws Exception {
        mockMvc.perform(delete(BASE + "/9"))
                .andExpect(status().isOk());

        verify(dogCriteriaService).removeCriteriaFromDog("D1", 9L);
    }
}
