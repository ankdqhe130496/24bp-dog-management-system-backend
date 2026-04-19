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
import vn.edu.fpt.bdbp.dogservice.dto.BreedCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingReadinessUpdateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.BreedService;
import vn.edu.fpt.bdbp.dogservice.service.DogService;
import vn.edu.fpt.bdbp.dogservice.util.enums.BreedingReadinessStatus;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BreedController.class)
@Import(WebMvcMethodSecurityImport.class)
@AutoConfigureMockMvc(addFilters = false)
class BreedControllerTest {

    private static final String BASE = ApiConstants.API_PREFIX + "/dogs";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private BreedService breedService;

    @MockitoBean
    private DogService dogService;

    @Test
    @WithMockUser(authorities = "BREED_VIEW")
    void getBreeds_returnsOk() throws Exception {
        when(breedService.getAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get(BASE + "/breeds").param("page", "0").param("size", "10"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "BREED_VIEW")
    void getBreedById_returnsOk() throws Exception {
        when(breedService.getById(1L)).thenReturn(new BreedResponseDto());

        mockMvc.perform(get(BASE + "/breeds/1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "BREED_CREATE")
    void createBreed_returnsCreated() throws Exception {
        BreedCreateDto dto = new BreedCreateDto();
        dto.setBreedName("X");
        when(breedService.create(any(BreedCreateDto.class))).thenReturn(new BreedResponseDto());

        mockMvc.perform(post(BASE + "/breeds")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(authorities = "DOG_UPDATE")
    void updateBreedingReadiness_returnsOk() throws Exception {
        BreedingReadinessUpdateDto dto = new BreedingReadinessUpdateDto();
        dto.setBreedingReadiness(BreedingReadinessStatus.READY);
        when(dogService.updateBreedingReadiness(eq("D1"), any())).thenReturn(new DogResponseDto());

        mockMvc.perform(patch(BASE + "/breeding/D1/readiness")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }
}
