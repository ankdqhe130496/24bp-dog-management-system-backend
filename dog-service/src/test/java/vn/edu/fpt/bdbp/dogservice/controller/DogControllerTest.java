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
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.config.WebMvcMethodSecurityImport;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.service.DogService;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DogController.class)
@Import(WebMvcMethodSecurityImport.class)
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
        when(dogService.searchDogs(isNull(), isNull(), isNull(), isNull(), isNull(), isNull(), isNull(), isNull(), isNull()))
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
    void createDog_missingUnitFields_returnsBadRequest() throws Exception {
        DogCreateDto dto = new DogCreateDto();
        dto.setName("Test");
        dto.setDogCode("D001");
        dto.setGender(Gender.MALE);
        dto.setDogStatusId(1L);

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(authorities = "DOG_VIEW")
    void getDogByDogCode_whenServiceThrowsBadRequest_returns400() throws Exception {
        when(dogService.getByDogCode("MISS")).thenThrow(new BadRequestException("Không tìm thấy"));

        mockMvc.perform(get(BASE + "/MISS"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(authorities = "DOG_VIEW")
    void getDogByDogCode_whenServiceThrowsRuntime_returns400() throws Exception {
        when(dogService.getByDogCode("ERR")).thenThrow(new RuntimeException("downstream"));

        mockMvc.perform(get(BASE + "/ERR"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(authorities = "DOG_CREATE")
    void createDog_returnsCreated() throws Exception {
        DogCreateDto dto = new DogCreateDto();
        dto.setName("Test");
        dto.setDogCode("D001");
        dto.setGender(Gender.MALE);
        dto.setDogStatusId(1L);
        dto.setUnitCode("U01");
        dto.setUnitName("Đơn vị 01");

        when(dogService.createDog(any(DogCreateDto.class))).thenReturn(new DogResponseDto());

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(authorities = "DOG_VIEW")
    void getAllDogsWithoutPaging_returnsOk() throws Exception {
        when(dogService.searchDogs(isNull(), isNull(), isNull(), isNull(), isNull(), isNull(), isNull(), isNull(), isNull()))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get(BASE + "/all"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DOG_UPDATE")
    void updateDog_returnsOk() throws Exception {
        DogUpdateDto dto = new DogUpdateDto();
        dto.setName("N");
        dto.setGender(Gender.FEMALE);
        dto.setDogStatusId(1L);
        dto.setDeath(false);

        when(dogService.updateDog(eq("D001"), any(DogUpdateDto.class))).thenReturn(new DogResponseDto());

        mockMvc.perform(put(BASE + "/D001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DOG_UPDATE")
    void updateDog_nameBlank_returnsBadRequest() throws Exception {
        DogUpdateDto dto = new DogUpdateDto();
        dto.setName("   ");
        dto.setGender(Gender.MALE);
        dto.setDogStatusId(1L);
        dto.setDeath(false);

        mockMvc.perform(put(BASE + "/D001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(authorities = "DOG_UPDATE")
    void updateDog_nameMissing_returnsBadRequest() throws Exception {
        Map<String, Object> body = new HashMap<>();
        body.put("gender", "MALE");
        body.put("dogStatusId", 1);
        body.put("death", false);

        mockMvc.perform(put(BASE + "/D001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(authorities = "DOG_UPDATE")
    void updateDog_genderMissing_returnsBadRequest() throws Exception {
        Map<String, Object> body = new HashMap<>();
        body.put("name", "N");
        body.put("dogStatusId", 1);
        body.put("death", false);

        mockMvc.perform(put(BASE + "/D001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(authorities = "DOG_UPDATE")
    void updateDog_dogStatusIdMissing_returnsBadRequest() throws Exception {
        Map<String, Object> body = new HashMap<>();
        body.put("name", "N");
        body.put("gender", "MALE");
        body.put("death", false);

        mockMvc.perform(put(BASE + "/D001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(authorities = "DOG_UPDATE")
    void updateDog_deathMissing_returnsBadRequest() throws Exception {
        Map<String, Object> body = new HashMap<>();
        body.put("name", "N");
        body.put("gender", "MALE");
        body.put("dogStatusId", 1);

        mockMvc.perform(put(BASE + "/D001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(authorities = "DOG_UPDATE")
    void updateDog_nameSingleCharacter_returnsOk() throws Exception {
        DogUpdateDto dto = new DogUpdateDto();
        dto.setName("A");
        dto.setGender(Gender.MALE);
        dto.setDogStatusId(1L);
        dto.setDeath(false);

        when(dogService.updateDog(eq("D001"), any(DogUpdateDto.class))).thenReturn(new DogResponseDto());

        mockMvc.perform(put(BASE + "/D001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "DOG_UPDATE")
    void updateDog_serviceThrowsBadRequest_returns400() throws Exception {
        DogUpdateDto dto = new DogUpdateDto();
        dto.setName("N");
        dto.setGender(Gender.MALE);
        dto.setDogStatusId(1L);
        dto.setDeath(false);

        when(dogService.updateDog(eq("D001"), any(DogUpdateDto.class)))
                .thenThrow(new BadRequestException("Không tìm thấy chó với mã: D001"));

        mockMvc.perform(put(BASE + "/D001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(authorities = "DOG_UPDATE")
    void updateDogCouple_returnsOk() throws Exception {
        when(dogService.updateDogCouple(eq("D001"), eq(5L))).thenReturn(new DogResponseDto());

        mockMvc.perform(patch(BASE + "/D001/couple").param("coupleId", "5"))
                .andExpect(status().isOk());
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
