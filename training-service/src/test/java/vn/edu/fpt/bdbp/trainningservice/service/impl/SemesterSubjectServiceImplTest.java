package vn.edu.fpt.bdbp.trainningservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.trainningservice.entity.SemesterSubject;
import vn.edu.fpt.bdbp.trainningservice.entity.Syllabus;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterSubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SyllabusRepository;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SemesterSubjectServiceImplTest {

    @Mock
    private SemesterSubjectRepository semesterSubjectRepository;
    @Mock
    private SyllabusRepository syllabusRepository;
    @Mock
    private MessageUtil messageUtil;

    @InjectMocks
    private SemesterSubjectServiceImpl semesterSubjectService;

    @Test
    void assignSyllabus_ValidIds_ShouldUpdateSuccessfully() {
        SemesterSubject ss = new SemesterSubject();
        Syllabus syllabus = new Syllabus();
        syllabus.setId(10L);

        when(semesterSubjectRepository.findBySemesterIdAndSubjectId(1L, 2L)).thenReturn(Optional.of(ss));
        when(syllabusRepository.findById(10L)).thenReturn(Optional.of(syllabus));

        semesterSubjectService.assignSyllabus(1L, 2L, 10L);

        assertEquals(syllabus, ss.getSyllabus());
        verify(semesterSubjectRepository).save(ss);
    }
}