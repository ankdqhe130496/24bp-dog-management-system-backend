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
import vn.edu.fpt.bdbp.dogservice.dto.AchievementCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.AchievementService;

import java.time.LocalDateTime;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AchievementController.class)
@Import(WebMvcMethodSecurityImport.class)
@AutoConfigureMockMvc(addFilters = false)
class AchievementControllerTest {

    private static final String BASE = ApiConstants.API_PREFIX + "/dogs/D1/achievements";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private AchievementService achievementService;

    @Test
    @WithMockUser(authorities = "ACHIEVEMENT_VIEW")
    void list_returnsOk() throws Exception {
        when(achievementService.listByDogCode("D1")).thenReturn(Collections.emptyList());

        mockMvc.perform(get(BASE).param("page", "0").param("size", "10"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "ACHIEVEMENT_CREATE")
    void create_returnsCreated() throws Exception {
        AchievementCreateDto dto = new AchievementCreateDto();
        dto.setTitle("T");
        dto.setAchievedAt(LocalDateTime.now());
        when(achievementService.create(eq("D1"), any())).thenReturn(new AchievementResponseDto());

        mockMvc.perform(post(BASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(authorities = "ACHIEVEMENT_DELETE")
    void delete_returnsOk() throws Exception {
        mockMvc.perform(delete(BASE + "/5"))
                .andExpect(status().isOk());

        verify(achievementService).delete("D1", 5L);
    }
}
