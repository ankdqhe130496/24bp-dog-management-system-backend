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
import vn.edu.fpt.bdbp.dogservice.config.MethodSecurityTestConfig;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.DogService;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;

import java.util.Collections;
import java.util.Map;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DogController.class)
@Import(MethodSecurityTestConfig.class)
@AutoConfigureMockMvc(addFilters = false)
class DogControllerTest {

    private static final String BASE = ApiConstants.API_PREFIX + "/dogs";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private DogService dogService;

    @Test
    void getAllDogs_withoutAuthentication_returnsUnauthorized() throws Exception {
        mockMvc.perform(get(BASE).param("page", "0").param("size", "10"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(authorities = "DOG_VIEW")
    void getAllDogs_withAuthority_returnsOk() throws Exception {
        when(dogService.searchDogs(isNull(), isNull(), isNull(), isNull(), isNull()))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get(BASE).param("page", "0").param("size", "10"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DOG_VIEW")
    void getDogByDogCode_returnsOk() throws Exception {
        when(dogService.getByDogCode("D001")).thenReturn(new DogResponseDto());

        mockMvc.perform(get(BASE + "/D001"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DOG_CREATE")
    void createDog_returnsCreated() throws Exception {
        DogCreateDto dto = new DogCreateDto();
        dto.setName("Test");
        dto.setDogCode("D001");
        dto.setGender(Gender.MALE);
        dto.setDogStatusId(1L);

        when(dogService.createDog(any(DogCreateDto.class))).thenReturn(new DogResponseDto());

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(authorities = "DOG_UPDATE")
    void patchStatus_returnsOk() throws Exception {
        when(dogService.updateDogStatus(eq("D001"), any())).thenReturn(new DogResponseDto());

        mockMvc.perform(patch(BASE + "/D001/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of("dogStatusId", 1))))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "BREED_VIEW")
    void getAllDogs_insufficientAuthority_returnsForbidden() throws Exception {
        mockMvc.perform(get(BASE).param("page", "0").param("size", "10"))
                .andExpect(status().isForbidden());
    }
}
