package vn.edu.fpt.bdbp.trainningservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterRepository;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SemesterServiceImplTest {

    @Mock
    private SemesterRepository semesterRepository;

    @Mock
    private MessageUtil messageUtil;

    @InjectMocks
    private SemesterServiceImpl semesterService;

    private Semester semester;

    @BeforeEach
    void setUp() {
        semester = new Semester();
        semester.setId(1L);
        semester.setName("SPRING 2026");
        semester.setStartDate(LocalDate.of(2026, 1, 1));
        semester.setEndDate(LocalDate.of(2026, 5, 1));
    }

    @Test
    void create_ShouldSaveSemesterSuccessfully() {
        when(semesterRepository.save(any(Semester.class))).thenReturn(semester);

        Semester result = semesterService.create("SPRING 2026", LocalDate.now(), LocalDate.now().plusMonths(4));

        assertNotNull(result);
        assertEquals("SPRING 2026", result.getName());
        verify(semesterRepository).save(any(Semester.class));
    }

    @Test
    void update_NonExistentId_ShouldThrowBadRequestException() {
        when(semesterRepository.findById(99L)).thenReturn(Optional.empty());
        when(messageUtil.getMessage(any())).thenReturn("Semester not exist");

        assertThrows(BadRequestException.class, () ->
                semesterService.update(99L, "New Name", LocalDate.now(), LocalDate.now())
        );
    }

    @Test
    void getById_ValidId_ShouldReturnSemester() {
        when(semesterRepository.findById(1L)).thenReturn(Optional.of(semester));

        Semester found = semesterService.getById(1L);

        assertEquals("SPRING 2026", found.getName());
        assertNotNull(found);
    }

    @Test
    void delete_ValidId_ShouldInvokeDelete() {
        when(semesterRepository.findById(1L)).thenReturn(Optional.of(semester));

        semesterService.delete(1L);

        verify(semesterRepository).delete(semester);
    }
}