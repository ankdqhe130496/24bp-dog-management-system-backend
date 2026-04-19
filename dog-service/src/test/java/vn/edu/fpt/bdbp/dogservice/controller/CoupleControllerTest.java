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
import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleDogsResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleStatusUpdateDto;
import vn.edu.fpt.bdbp.dogservice.service.CoupleService;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;

import java.time.LocalDate;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CoupleController.class)
@Import(WebMvcMethodSecurityImport.class)
@AutoConfigureMockMvc(addFilters = false)
class CoupleControllerTest {

    private static final String BASE = ApiConstants.API_PREFIX + "/dogs/couples";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CoupleService coupleService;

    @Test
    @WithMockUser(authorities = "COUPLE_VIEW")
    void getAllCouples_returnsOk() throws Exception {
        when(coupleService.getAllCouples()).thenReturn(Collections.emptyList());

        mockMvc.perform(get(BASE).param("page", "0").param("size", "10"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "COUPLE_CREATE")
    void createCouple_returnsCreated() throws Exception {
        CoupleCreateDto dto = new CoupleCreateDto();
        dto.setDadDogCode("DAD");
        dto.setMomDogCode("MOM");
        dto.setMatingDate(LocalDate.now());
        dto.setStatus(CoupleStatus.READY_TO_MATE);
        when(coupleService.createCouple(any(CoupleCreateDto.class))).thenReturn(new CoupleResponseDto());

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(authorities = "COUPLE_VIEW")
    void getChildrenByCouple_returnsOk() throws Exception {
        when(coupleService.getDogsByCoupleId(1L))
                .thenReturn(new CoupleDogsResponseDto(new CoupleResponseDto(), Collections.emptyList()));

        mockMvc.perform(get(BASE + "/1/children").param("page", "0").param("size", "10"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "COUPLE_VIEW")
    void getBreedingMales_returnsOk() throws Exception {
        when(coupleService.getBreedingMaleDogs(null, null)).thenReturn(Collections.emptyList());

        mockMvc.perform(get(BASE + "/males"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "COUPLE_UPDATE")
    void updateCoupleStatus_returnsOk() throws Exception {
        CoupleStatusUpdateDto dto = new CoupleStatusUpdateDto();
        dto.setStatus(CoupleStatus.MONITORING);
        when(coupleService.updateCoupleStatus(eq(1L), eq(CoupleStatus.MONITORING))).thenReturn(new CoupleResponseDto());

        mockMvc.perform(patch(BASE + "/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }
}
