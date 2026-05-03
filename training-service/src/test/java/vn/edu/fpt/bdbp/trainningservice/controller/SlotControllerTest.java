package vn.edu.fpt.bdbp.trainningservice.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Slot;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.SlotService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class SlotControllerTest {

    private MockMvc mockMvc;

    @Mock private SlotService slotService;
    @Mock private HistoryLogService historyLogService;
    @Mock private MessageUtil messageUtil;

    @InjectMocks private SlotController slotController;

    private Slot slot;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(slotController).build();
        lenient().when(messageUtil.getMessage(anyString())).thenReturn("Success Message");

        slot = new Slot();
        slot.setId(1L);
        slot.setTitle("Slot 1");
        slot.setDuration(90);
        slot.setSlotOrder(1);
    }

    @Test
    void create_Success() throws Exception {
        when(slotService.create(any(SlotRequest.class))).thenReturn(slot);

        mockMvc.perform(post("/api/slots")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Username", "admin")
                        .content("{\"title\": \"Slot 1\", \"duration\": 90}"))
                .andExpect(status().isOk());
    }

    @Test
    void get_Success() throws Exception {
        when(slotService.get(anyLong())).thenReturn(slot);

        mockMvc.perform(get("/api/slots/1"))
                .andExpect(status().isOk());
    }
}