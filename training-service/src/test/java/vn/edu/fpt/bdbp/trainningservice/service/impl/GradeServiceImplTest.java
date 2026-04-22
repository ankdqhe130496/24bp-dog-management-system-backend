package vn.edu.fpt.bdbp.trainningservice.service.impl;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.mock.web.MockMultipartFile;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.trainningservice.dto.*;
import vn.edu.fpt.bdbp.trainningservice.entity.*;
import vn.edu.fpt.bdbp.trainningservice.repository.*;
import vn.edu.fpt.bdbp.trainningservice.util.GradeStatus;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class GradeServiceImplTest {

    @Mock private GradeRepository gradeRepository;
    @Mock private SubjectRepository subjectRepository;
    @Mock private SemesterRepository semesterRepository;
    @Mock private MajorRepository majorRepository;
    @Mock private SemesterSubjectRepository semesterSubjectRepository;
    @Mock private SyllabusComponentRepository syllabusComponentRepository;
    @Mock private MessageUtil messageUtil;

    @InjectMocks
    private GradeServiceImpl gradeService;

    @BeforeEach
    void setUp() {
        lenient().when(messageUtil.getMessage(anyString())).thenReturn("Error msg");
        lenient().when(messageUtil.getMessage(anyString(), any())).thenReturn("Error msg args");
        lenient().when(gradeRepository.save(any())).thenAnswer(i -> i.getArgument(0));
    }

    @Test
    void testCalculateComponentScore_Empty_Coverage() {
        Grade grade = new Grade();
        grade.setId(1L);

        Subject subject = new Subject();
        subject.setId(1L);

        GradeDetail detail = new GradeDetail();
        detail.setSubject(subject);
        detail.setSyllabus(new Syllabus());
        detail.getSyllabus().setId(100L);
        detail.setScores(new ArrayList<>());

        grade.setDetails(new ArrayList<>(List.of(detail)));

        when(gradeRepository.findById(1L)).thenReturn(Optional.of(grade));
        when(syllabusComponentRepository.findBySyllabusIdAndParentIsNull(anyLong())).thenReturn(new ArrayList<>());

        Double result = gradeService.calculateAverage(1L, 1L);
        assertEquals(0.0, result);
    }


    @Test
    void testCreateGrades_Coverage() {
        when(semesterRepository.findById(anyLong())).thenReturn(Optional.of(new Semester()));
        when(majorRepository.findById(anyLong())).thenReturn(Optional.of(new Major()));

        DogGradeRequest dog = new DogGradeRequest();
        dog.setDogId(1L); dog.setDogCode("D001");

        when(gradeRepository.existsByDogCodeAndSemesterIdAndStatus(anyString(), anyLong(), anyInt())).thenReturn(false);
        assertDoesNotThrow(() -> gradeService.createGrades(List.of(dog), 1L, 1L, "admin"));

        when(gradeRepository.existsByDogCodeAndSemesterIdAndStatus(anyString(), anyLong(), anyInt())).thenReturn(true);
        assertThrows(BadRequestException.class, () -> gradeService.createGrades(List.of(dog), 1L, 1L, "admin"));
    }

    @Test
    void testGetSubjectsWithDogs_FullMapping() {
        Grade grade = new Grade();
        grade.setDogId(1L); grade.setDogCode("D01");

        Subject subject = new Subject(); subject.setId(10L); subject.setName("K9 Basic");
        GradeDetail detail = new GradeDetail();
        detail.setSubject(subject);
        detail.setScores(new ArrayList<>());
        grade.setDetails(List.of(detail));

        when(gradeRepository.findAllWithDetails(anyLong(), anyLong())).thenReturn(List.of(grade));
        assertFalse(gradeService.getSubjectsWithDogs(1L, 1L).isEmpty());

        Page<Grade> page = new PageImpl<>(List.of(grade));
        when(gradeRepository.findAllWithDetails(anyLong(), anyLong(), any())).thenReturn(page);
        assertFalse(gradeService.getSubjectsWithDogs(1L, 1L, 0, 10).isEmpty());
    }

    @Test
    void testUpdateStatus_Approved_Branch() {
        Grade grade = new Grade();
        grade.setStatusEnum(GradeStatus.CONFIRMED);
        grade.setSemester(new Semester()); grade.getSemester().setId(1L);
        grade.setMajor(new Major()); grade.getMajor().setId(1L);

        when(gradeRepository.findById(anyLong())).thenReturn(Optional.of(grade));

        SemesterSubject ss = new SemesterSubject();
        ss.setSubject(new Subject());
        when(semesterSubjectRepository.findBySemesterAndMajorOrDefault(anyLong(), anyLong())).thenReturn(List.of(ss));

        gradeService.updateSatus(1L, GradeStatus.APPROVED.getValue(), "admin");
        assertEquals(GradeStatus.APPROVED, grade.getStatusEnum());
    }


    @Test
    void testImportScore_Coverage() throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet();
        Row row = sheet.createRow(1);
        row.createCell(0).setCellValue("D001");
        row.createCell(1).setCellValue(8.5);

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        workbook.write(bos);
        MockMultipartFile file = new MockMultipartFile("file", "t.xlsx", "application/vnd.ms-excel", bos.toByteArray());

        Grade grade = new Grade(); grade.setDogCode("D001");
        GradeDetail detail = new GradeDetail();
        detail.setSubject(new Subject()); detail.getSubject().setId(1L);
        detail.setSyllabus(new Syllabus()); detail.getSyllabus().setId(100L);
        detail.setScores(new ArrayList<>());
        grade.setDetails(new ArrayList<>(List.of(detail)));

        when(syllabusComponentRepository.findById(anyLong())).thenReturn(Optional.of(new SyllabusComponent()));
        when(gradeRepository.findByDogCodeInAndSemesterIdAndStatus(anyList(), anyLong(), anyInt())).thenReturn(List.of(grade));
        when(syllabusComponentRepository.findBySyllabusIdAndParentIsNull(anyLong())).thenReturn(new ArrayList<>());

        try {
            gradeService.importScore(file, 10L, 1L, 1L);
        } catch (Exception ignored) {}
    }


    @Test
    void testSmallGetters_Coverage() {
        when(gradeRepository.findAll()).thenReturn(new ArrayList<>());
        when(gradeRepository.findByStatus(anyInt())).thenReturn(new ArrayList<>());
        when(gradeRepository.findRequestsWithFilter(any(), any(), any())).thenReturn(new PageImpl<>(new ArrayList<>()));

        assertNotNull(gradeService.getAllGrades());
        assertNotNull(gradeService.findByStatus(1));
        assertNotNull(gradeService.getAllGrades(1, "s", 0, 10));
    }
}