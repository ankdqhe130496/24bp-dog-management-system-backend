package vn.edu.fpt.bdbp.trainningservice.service.impl;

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
import org.springframework.data.domain.Pageable;
import org.springframework.test.util.ReflectionTestUtils;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectRequest;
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
public class SemesterSubjectServiceImplTest {

    // CHỈ DÙNG 1 MOCK DUY NHẤT CHO REPOSITORY
    @Mock private SemesterSubjectRepository semesterSubjectRepository;

    @Mock private SemesterRepository semesterRepository;
    @Mock private SubjectRepository subjectRepository;
    @Mock private MajorRepository majorRepository;
    @Mock private SyllabusRepository syllabusRepository;
    @Mock private MajorSubjectTemplateRepository majorTemplateRepository;
    @Mock private MessageUtil messageUtil;

    @InjectMocks
    private SemesterSubjectServiceImpl service;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(service, "repository", semesterSubjectRepository);
        ReflectionTestUtils.setField(service, "semesterSubjectRepository", semesterSubjectRepository);


        lenient().when(semesterSubjectRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));


        lenient().when(messageUtil.getMessage(anyString())).thenReturn("Error Message");
        lenient().when(messageUtil.getMessage(anyString(), any())).thenReturn("Error Message Args");
    }

    @Test
    void create_FullCoverage() {
        when(semesterRepository.findById(anyLong())).thenReturn(Optional.of(new Semester()));
        when(subjectRepository.findById(anyLong())).thenReturn(Optional.of(new Subject()));
        when(majorRepository.findById(anyLong())).thenReturn(Optional.of(new Major()));

        assertNotNull(service.create(1L, 1L, 1L));
        assertNotNull(service.create(1L, 1L, null));
    }

    @Test
    void addSubjectsToMajor_FullLogic() {
        when(semesterRepository.findById(anyLong())).thenReturn(Optional.of(new Semester()));
        when(majorRepository.findById(anyLong())).thenReturn(Optional.of(new Major()));

        when(semesterSubjectRepository.existsBySemesterIdAndMajorId(anyLong(), anyLong())).thenReturn(true);

        Subject subject = new Subject(); subject.setId(10L);
        when(subjectRepository.findById(anyLong())).thenReturn(Optional.of(subject));

        Syllabus syllabus = new Syllabus(); syllabus.setId(100L);
        when(syllabusRepository.findById(anyLong())).thenReturn(Optional.of(syllabus));

        SubjectRequest req = new SubjectRequest();
        req.setId(10L); req.setWeight(20); req.setSyllabusId(100L);

        assertDoesNotThrow(() -> service.addSubjectsToMajor(1L, 1L, List.of(req)));
    }

    @Test
    void getSubjectsIncludingCommon_StreamCoverage() {
        SemesterSubject ss1 = new SemesterSubject(); ss1.setSubject(new Subject());
        SemesterSubject ss2 = new SemesterSubject(); ss2.setSubject(new Subject());

        when(semesterSubjectRepository.findBySemesterIdAndMajorIdAndSubjectIsNotNull(anyLong(), anyLong()))
                .thenReturn(List.of(ss1));
        when(semesterSubjectRepository.findBySemesterIdAndMajorIsNullAndSubjectIsNotNull(anyLong()))
                .thenReturn(List.of(ss2));

        List<SemesterSubject> result = service.getSubjectsIncludingCommon(1L, 1L);
        assertEquals(2, result.size());
    }

    @Test
    void getSyllabusesBySemesterAndSubject_Coverage() {
        SemesterSubject ss = new SemesterSubject();
        Syllabus syllabus = new Syllabus();
        syllabus.setSyllabusComponents(new ArrayList<>());
        ss.setSyllabus(syllabus);

        when(semesterSubjectRepository.findBySemesterIdAndSubjectId(anyLong(), anyLong())).thenReturn(Optional.of(ss));

        assertNotNull(service.getSyllabusesBySemesterAndSubject(1L, 1L));

        ss.setSyllabus(null);
        assertThrows(BadRequestException.class, () -> service.getSyllabusesBySemesterAndSubject(1L, 1L));
    }

    @Test
    void paginationMethods_Coverage() {
        Page<SemesterSubject> page = new PageImpl<>(List.of(new SemesterSubject()));
        when(semesterSubjectRepository.findBySemesterIdAndSubjectIsNotNull(anyLong(), any())).thenReturn(page);
        when(semesterSubjectRepository.findBySemesterAndMajorOrDefault(anyLong(), anyLong(), any())).thenReturn(page);

        assertNotNull(service.getSubjectsBySemesterId(1L, 0, 10));
        assertNotNull(service.getSubjectsIncludingCommon(1L, 1L, 0, 10));
    }

    @Test
    void addMajorsToSemester_Coverage() {
        when(semesterRepository.findById(anyLong())).thenReturn(Optional.of(new Semester()));
        when(majorRepository.findById(anyLong())).thenReturn(Optional.of(new Major()));
        when(semesterSubjectRepository.existsBySemesterIdAndMajorId(anyLong(), anyLong())).thenReturn(false);

        assertDoesNotThrow(() -> service.addMajorsToSemester(1L, List.of(1L)));
    }
}