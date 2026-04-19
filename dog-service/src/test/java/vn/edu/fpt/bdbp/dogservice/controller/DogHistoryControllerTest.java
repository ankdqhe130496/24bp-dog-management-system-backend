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
import vn.edu.fpt.bdbp.dogservice.service.DogService;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DogHistoryController.class)
@Import(WebMvcMethodSecurityImport.class)
@AutoConfigureMockMvc(addFilters = false)
class DogHistoryControllerTest {

    private static final String BASE = ApiConstants.API_PREFIX + "/dogs";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DogService dogService;

    @Test
    @WithMockUser(authorities = "DOG_VIEW")
    void getDogHistory_returnsOk() throws Exception {
        when(dogService.searchDogHistory(eq("D1"), isNull(), isNull(), isNull(), isNull()))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get(BASE + "/D1/history").param("page", "0").param("size", "10"))
                .andExpect(status().isOk());
    }
}
