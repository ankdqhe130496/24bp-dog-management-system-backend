package vn.edu.fpt.bdbp.trainningservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.trainningservice.dto.ClassRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.*;
import vn.edu.fpt.bdbp.trainningservice.repository.*;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class ClassServiceImplTest {

    @Mock private ClassRepository classRepository;
    @Mock private SemesterRepository semesterRepository;
    @Mock private MajorRepository majorRepository;
    @Mock private TimetableRepository timetableRepository;
    @Mock private SlotRepository slotRepository;
    @Mock private MessageUtil messageUtil;

    @InjectMocks
    private ClassServiceImpl classService;

    @BeforeEach
    void setUp() {
        // CỰC KỲ QUAN TRỌNG: Ép các lệnh save trả về object, không trả về null
        when(classRepository.save(any())).thenAnswer(i -> i.getArguments()[0]);
        when(timetableRepository.save(any())).thenAnswer(i -> i.getArguments()[0]);
        when(messageUtil.getMessage(anyString())).thenReturn("Error Message");
    }

    @Test
    void createClass_AllBranches() {
        ClassRequest req = new ClassRequest();
        req.setClassCode("C01"); req.setSemesterId(1L); req.setMajorId(1L);
        req.setMaxStudents(10);

        when(semesterRepository.findById(anyLong())).thenReturn(Optional.of(new Semester()));
        when(majorRepository.findById(anyLong())).thenReturn(Optional.of(new Major()));

        // Nhánh 1: Mã lớp đã tồn tại
        when(classRepository.existsByClassCodeAndSemesterId(anyString(), anyLong())).thenReturn(true);
        assertThrows(BadRequestException.class, () -> classService.createClass(req, "nga"));

        // Nhánh 2: Thành công (Major không null)
        when(classRepository.existsByClassCodeAndSemesterId(anyString(), anyLong())).thenReturn(false);
        assertNotNull(classService.createClass(req, "nga"));

        // Nhánh 3: Thành công (Major null)
        req.setMajorId(null);
        assertNotNull(classService.createClass(req, "nga"));
    }

    @Test
    void assignStudents_Success() {
        ClassEntity clazz = new ClassEntity();
        clazz.setDogCodes(new ArrayList<>());
        when(classRepository.findById(anyLong())).thenReturn(Optional.of(clazz));

        classService.assignStudents(1L, List.of("DOG01", "DOG02"), "nga");

        assertEquals(2, clazz.getDogCodes().size());
        verify(classRepository, atLeastOnce()).save(clazz);
    }

    @Test
    void transferStudent_FullCoverage() {
        ClassEntity from = new ClassEntity(); from.setDogCodes(new ArrayList<>(List.of("D01")));
        ClassEntity to = new ClassEntity(); to.setDogCodes(new ArrayList<>());

        when(classRepository.findById(1L)).thenReturn(Optional.of(from));
        when(classRepository.findById(2L)).thenReturn(Optional.of(to));


        assertThrows(BadRequestException.class, () -> classService.transferStudent("D02", 1L, 2L, "admin"));


        classService.transferStudent("D01", 1L, 2L, "admin");
        assertFalse(from.getDogCodes().contains("D01"));
        assertTrue(to.getDogCodes().contains("D01"));
    }

    @Test
    void addTimetable_FullCoverage() {
        ClassEntity clazz = new ClassEntity();
        clazz.setTeacherName("Thay Son");
        clazz.setSemester(new Semester());
        when(classRepository.findById(anyLong())).thenReturn(Optional.of(clazz));
        when(slotRepository.findById(anyLong())).thenReturn(Optional.of(new Slot()));

        TimetableRequest req = new TimetableRequest();
        req.setSyllabusSlotId(10L);
        req.setClassId(1L);


        assertDoesNotThrow(() -> classService.addTimetableToClass(1L, req, "nga"));


        assertDoesNotThrow(() -> classService.addTimetableToClasses(List.of(1L), List.of(req), "nga"));
    }

    @Test
    void getAndDeleteMethods_Coverage() {
        ClassEntity clazz = new ClassEntity();
        clazz.setSemester(new Semester());
        clazz.setMajor(new Major());
        clazz.setDogCodes(new ArrayList<>());

        when(classRepository.findById(anyLong())).thenReturn(Optional.of(clazz));
        when(classRepository.findBySemesterIdAndMajorId(anyLong(), anyLong())).thenReturn(List.of(clazz));
        when(classRepository.findBySemesterIdAndMajorId(anyLong(), anyLong(), any())).thenReturn(new PageImpl<>(List.of(clazz)));
        when(classRepository.findBySemesterId(anyLong())).thenReturn(List.of(clazz));

        assertNotNull(classService.getById(1L));
        assertFalse(classService.getClassesBySemesterAndMajor(1L, 1L).isEmpty());
        assertNotNull(classService.getClassesBySemesterAndMajor(1L, 1L, 0, 10));
        assertFalse(classService.getClassesBySemester(1L).isEmpty());

        assertDoesNotThrow(() -> classService.deleteClass(1L));
    }
}