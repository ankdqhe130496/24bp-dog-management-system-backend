package vn.edu.fpt.bdbp.trainningservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusComponentRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.*;
import vn.edu.fpt.bdbp.trainningservice.repository.SubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SyllabusComponentRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SyllabusRepository;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class SyllabusServiceImplTest {

    @Mock private SyllabusRepository syllabusRepository;
    @Mock private SubjectRepository subjectRepository;
    @Mock private SyllabusComponentRepository syllabusComponentRepository;
    @Mock private MessageUtil messageUtil;

    @InjectMocks
    private SyllabusServiceImpl syllabusService;

    @Test
    void createSyllabus_Success_Coverage() {
        Subject subject = new Subject();
        subject.setId(1L);
        when(subjectRepository.findById(1L)).thenReturn(Optional.of(subject));
        when(syllabusRepository.save(any())).thenAnswer(i -> i.getArguments()[0]);

        SyllabusRequest req = new SyllabusRequest();
        req.setSubjectId(1L);
        req.setTitle("Syllabus K9");

        SyllabusComponentRequest compReq = new SyllabusComponentRequest();
        compReq.setName("Final Exam");
        compReq.setWeight(1.0); // Tổng = 1.0 để pass validate
        req.setComponents(List.of(compReq));

        assertDoesNotThrow(() -> syllabusService.createSyllabus(req, "nga"));
        verify(syllabusRepository).save(any());
    }

    @Test
    void createSyllabus_InvalidWeight_ShouldThrowException() {
        when(subjectRepository.findById(anyLong())).thenReturn(Optional.of(new Subject()));
        when(messageUtil.getMessage(anyString())).thenReturn("Trọng số không bằng 1");

        SyllabusRequest request = new SyllabusRequest();
        request.setSubjectId(1L);

        SyllabusComponentRequest compReq = new SyllabusComponentRequest();
        compReq.setName("Quiz");
        compReq.setWeight(0.5);
        request.setComponents(List.of(compReq));

        assertThrows(RuntimeException.class, () -> syllabusService.createSyllabus(request, "nga"));
    }

    @Test
    void getBySubject_Methods_Coverage() {
        when(syllabusRepository.findBySubjectId(anyLong())).thenReturn(List.of(new Syllabus()));

        assertFalse(syllabusService.getBySubject(1L).isEmpty());
        assertFalse(syllabusService.getBySubjectId(1L).isEmpty());
    }

    @Test
    void getBySyllabusId_BuildTree_FullCoverage() {
        SyllabusComponent parent = new SyllabusComponent();
        parent.setId(10L);
        SyllabusComponent child = new SyllabusComponent();
        child.setId(11L); child.setParent(parent);

        when(syllabusComponentRepository.findBySyllabusId(1L)).thenReturn(List.of(parent, child));

        List<SyllabusComponent> roots = syllabusService.getBySyllabusId(1L);
        assertEquals(1, roots.size());
        assertEquals(1, roots.get(0).getChildren().size());
    }

    @Test
    void activateSyllabus_Coverage() {
        Syllabus s = new Syllabus();
        s.setSubject(new Subject()); s.getSubject().setId(1L);
        when(syllabusRepository.findById(1L)).thenReturn(Optional.of(s));
        when(syllabusRepository.findBySubjectId(1L)).thenReturn(List.of(s));

        assertDoesNotThrow(() -> syllabusService.activateSyllabus(1L));
    }

    @Test
    void updateSyllabus_Coverage() {
        Syllabus old = new Syllabus();
        old.setVersion(1.0); old.setSubject(new Subject());
        when(syllabusRepository.findById(1L)).thenReturn(Optional.of(old));

        SyllabusRequest req = new SyllabusRequest();
        req.setSubjectId(1L);

        SyllabusComponentRequest comp = new SyllabusComponentRequest();
        comp.setWeight(1.0);
        req.setComponents(List.of(comp));

        assertDoesNotThrow(() -> syllabusService.updateSyllabus(1L, req, "nga"));
    }
    @Test
    void getAll_Coverage() {
        when(syllabusRepository.findAllAndSearch(anyString(), any())).thenReturn(new PageImpl<>(new ArrayList<>()));
        when(syllabusRepository.findAll(any(PageRequest.class))).thenReturn(new PageImpl<>(new ArrayList<>()));

        assertNotNull(syllabusService.getAll("Java", 0, 10));
        assertNotNull(syllabusService.getAll(null, 0, 10));
    }

    @Test
    void getById_And_Delete_Coverage() {
        Syllabus s = new Syllabus();
        when(syllabusRepository.findById(1L)).thenReturn(Optional.of(s));

        assertNotNull(syllabusService.getById(1L));
        assertDoesNotThrow(() -> syllabusService.deleteSyllabus(1L));
    }
}