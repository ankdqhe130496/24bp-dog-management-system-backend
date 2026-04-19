package vn.edu.fpt.bdbp.dogservice.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.dogservice.config.WebMvcMethodSecurityImport;
import vn.edu.fpt.bdbp.dogservice.dto.DogCurrentFeedingPlanResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogFeedingStatisticsResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.FeedingPlanService;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FeedingPlanController.class)
@Import(WebMvcMethodSecurityImport.class)
@AutoConfigureMockMvc(addFilters = false)
class FeedingPlanControllerTest {

    private static final String BASE = ApiConstants.API_PREFIX + "/dogs/feeding";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FeedingPlanService feedingPlanService;

    @Test
    @WithMockUser(authorities = "FEEDING_VIEW")
    void listPlans_returnsOk() throws Exception {
        when(feedingPlanService.listPlans(null)).thenReturn(Collections.emptyList());

        mockMvc.perform(get(BASE + "/plans").param("page", "0").param("size", "10"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "FEEDING_VIEW")
    void getCurrentPlanForDog_returnsOk() throws Exception {
        when(feedingPlanService.getCurrentPlanForDog(any(), any())).thenReturn(new DogCurrentFeedingPlanResponseDto());

        mockMvc.perform(get(BASE + "/D1/current-plan"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "FEEDING_VIEW")
    void feedingStatistics_returnsOk() throws Exception {
        when(feedingPlanService.getFeedingStatistics()).thenReturn(new DogFeedingStatisticsResponseDto());

        mockMvc.perform(get(BASE + "/statistics"))
                .andExpect(status().isOk());
    }
}
