package vn.edu.fpt.bdbp.trainningservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.entity.Slot;
import vn.edu.fpt.bdbp.trainningservice.entity.TimetableEntry;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SlotRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.TimetableRepository;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class TimetableServiceImplTest {

    @Mock private TimetableRepository timetableRepository;
    @Mock private SemesterRepository semesterRepository;
    @Mock private SlotRepository slotRepository;
    @Mock private MessageUtil messageUtil;

    @InjectMocks
    private TimetableServiceImpl timetableService;

    private TimetableRequest request;

    @BeforeEach
    void setUp() {
        request = new TimetableRequest();
        request.setDate(LocalDate.of(2026, 5, 10));
        request.setStartTime(LocalTime.of(8, 0));
        request.setEndTime(LocalTime.of(9, 30));
        request.setSlotIndex(1);
        request.setSubjectName("K9 Obedience");
        request.setTeacher("Trainer A");
        request.setLocation("Room 101");
        request.setSyllabusSlotId(1L);

        when(messageUtil.getMessage(anyString())).thenReturn("Error message");
        // Ép save trả về chính nó
        when(timetableRepository.save(any())).thenAnswer(i -> i.getArgument(0));
    }

    @Test
    void getBySemester_Success() {
        when(timetableRepository.findBySemesterId(1L)).thenReturn(List.of(new TimetableEntry()));
        List<TimetableEntry> result = timetableService.getBySemester(1L);
        assertFalse(result.isEmpty());
    }

    @Test
    void createTimetable_SemesterNotFound_ShouldThrowException() {
        when(semesterRepository.findById(anyLong())).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> timetableService.create(1L, request));
    }

    @Test
    void createTimetable_SlotNotFound_ShouldThrowException() {
        when(semesterRepository.findById(anyLong())).thenReturn(Optional.of(new Semester()));
        when(slotRepository.findById(anyLong())).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> timetableService.create(1L, request));
    }

    @Test
    void updateTimetable_Success() {
        TimetableEntry existingEntry = new TimetableEntry();
        existingEntry.setId(1L);

        when(timetableRepository.findById(1L)).thenReturn(Optional.of(existingEntry));
        when(slotRepository.findById(1L)).thenReturn(Optional.of(new Slot()));

        TimetableEntry result = timetableService.update(1L, request);

        assertNotNull(result);
        assertEquals("K9 Obedience", result.getSubjectName());
        verify(timetableRepository).save(any());
    }

    @Test
    void updateTimetable_NotFound_ShouldThrowException() {
        when(timetableRepository.findById(anyLong())).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> timetableService.update(1L, request));
    }

    @Test
    void updateTimetable_WithoutSlotId_Success() {
        TimetableEntry existingEntry = new TimetableEntry();
        request.setSyllabusSlotId(null); // Nhánh if (req.getSyllabusSlotId() != null) = false

        when(timetableRepository.findById(1L)).thenReturn(Optional.of(existingEntry));

        assertNotNull(timetableService.update(1L, request));
        verify(slotRepository, never()).findById(anyLong());
    }

    @Test
    void deleteTimetable_Success() {
        assertDoesNotThrow(() -> timetableService.delete(1L));
        verify(timetableRepository).deleteById(1L);
    }
}