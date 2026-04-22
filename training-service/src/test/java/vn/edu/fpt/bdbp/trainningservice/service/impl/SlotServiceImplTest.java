package vn.edu.fpt.bdbp.trainningservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import vn.edu.fpt.bdbp.trainningservice.dto.SlotRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Slot;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusWeek;
import vn.edu.fpt.bdbp.trainningservice.repository.SlotRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SyllabusWeekRepository;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT) // Sửa lỗi Unnecessary Stubbing
public class SlotServiceImplTest {

    @Mock private SlotRepository slotRepository;
    @Mock private SyllabusWeekRepository weekRepository;
    @Mock private MessageUtil messageUtil;

    @InjectMocks
    private SlotServiceImpl slotService;

    @Test
    void createSlot_Success() {

        SlotRequest req = new SlotRequest();
        req.setWeekId(1L);
        req.setTitle("Slot 1");
        req.setSlotOrder(1);

        SyllabusWeek week = new SyllabusWeek();
        week.setId(1L);

        Mockito.when(weekRepository.findById(1L)).thenReturn(Optional.of(week));
        Mockito.when(slotRepository.save(any(Slot.class))).thenAnswer(i -> i.getArguments()[0]);

        Slot result = slotService.create(req);

        assertNotNull(result);
        assertEquals("Slot 1", result.getTitle());
        assertEquals(week, result.getWeek());
        verify(slotRepository).save(any(Slot.class));
    }

    @Test
    void createSlot_WeekNotFound_ShouldThrowException() {
        // Arrange
        SlotRequest req = new SlotRequest();
        req.setWeekId(99L);

        Mockito.when(weekRepository.findById(99L)).thenReturn(Optional.empty());
        Mockito.when(messageUtil.getMessage(anyString())).thenReturn("Week not found");

        assertThrows(RuntimeException.class, () -> slotService.create(req));
    }

    @Test
    void getSlot_Success() {

        Slot slot = new Slot();
        slot.setId(1L);
        Mockito.when(slotRepository.findById(1L)).thenReturn(Optional.of(slot));

        Slot result = slotService.get(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void getSlot_NotFound_ShouldThrowException() {
        // Test nhánh lỗi của hàm get()
        Mockito.when(slotRepository.findById(anyLong())).thenReturn(Optional.empty());
        Mockito.when(messageUtil.getMessage(any())).thenReturn("Slot not found");

        assertThrows(RuntimeException.class, () -> slotService.get(99L));
    }
}