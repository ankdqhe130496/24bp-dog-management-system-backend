package vn.edu.fpt.bdbp.trainningservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.trainningservice.entity.*;
import vn.edu.fpt.bdbp.trainningservice.repository.GradeRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterSubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.util.GradeStatus;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GradeServiceImplTest {

    @Mock
    private GradeRepository gradeRepository;

    @Mock
    private SemesterSubjectRepository semesterSubjectRepository;

    @Mock
    private MessageUtil messageUtil;

    @InjectMocks
    private GradeServiceImpl gradeService;

    private Grade grade;
    private Semester semester;
    private Major major;

    @BeforeEach
    void setUp() {
        semester = new Semester();
        semester.setId(1L);

        major = new Major();
        major.setId(1L);

        grade = new Grade();
        grade.setId(100L);
        grade.setDogCode("DOG001");
        grade.setSemester(semester);
        grade.setMajor(major);
    }

    @Test
    void updateStatus_ToConfirmed_Success() {
        // Arrange: Trạng thái hiện tại phải là READY mới CONFIRMED được
        grade.setStatusEnum(GradeStatus.READY);
        when(gradeRepository.findById(100L)).thenReturn(Optional.of(grade));
        when(gradeRepository.existsByDogCodeAndSemesterIdAndStatus(any(), any(), anyInt())).thenReturn(false);

        // Act
        gradeService.updateSatus(100L, GradeStatus.CONFIRMED.getValue(), "test_user");

        // Assert
        assertEquals(GradeStatus.CONFIRMED, grade.getStatusEnum());
        assertEquals("test_user", grade.getConfirmBy());
        assertNotNull(grade.getConfirmAt());
        verify(gradeRepository).save(grade);
    }

    @Test
    void updateStatus_ToApproved_Success() {
        // Arrange: Trạng thái hiện tại phải là CONFIRMED mới APPROVED được
        grade.setStatusEnum(GradeStatus.CONFIRMED);
        when(gradeRepository.findById(100L)).thenReturn(Optional.of(grade));

        SemesterSubject ss = new SemesterSubject();
        ss.setSubject(new Subject());
        ss.setWeight(50);
        when(semesterSubjectRepository.findBySemesterAndMajorOrDefault(1L, 1L)).thenReturn(List.of(ss));

        // Act
        gradeService.updateSatus(100L, GradeStatus.APPROVED.getValue(), "admin_user");

        // Assert
        assertEquals(GradeStatus.APPROVED, grade.getStatusEnum());
        assertEquals("admin_user", grade.getApproveBy());
        assertFalse(grade.getDetails().isEmpty());
        assertEquals(1, grade.getDetails().size());
        verify(gradeRepository).save(grade);
    }

    @Test
    void updateStatus_ToRejected_Success() {
        // Arrange: REJECTED thường không quan tâm trạng thái cũ trong code của bạn
        when(gradeRepository.findById(100L)).thenReturn(Optional.of(grade));

        // Act
        gradeService.updateSatus(100L, GradeStatus.REJECTED.getValue(), "admin_user");

        // Assert
        assertEquals(GradeStatus.REJECTED, grade.getStatusEnum());
        verify(gradeRepository).save(grade);
    }

    @Test
    void updateStatus_DogCodeAlreadyApproved_ThrowsException() {
        // Arrange: Giả lập đã có một bản ghi DogCode này được APPROVED trước đó
        when(gradeRepository.findById(100L)).thenReturn(Optional.of(grade));
        when(gradeRepository.existsByDogCodeAndSemesterIdAndStatus(eq("DOG001"), eq(1L), eq(GradeStatus.APPROVED.getValue())))
                .thenReturn(true);
        when(messageUtil.getMessage(any(), any())).thenReturn("Dog exist");

        // Act & Assert: Target là CONFIRMED (khác REJECTED) thì phải văng lỗi
        assertThrows(BadRequestException.class, () ->
                gradeService.updateSatus(100L, GradeStatus.CONFIRMED.getValue(), "user")
        );
    }

    @Test
    void updateStatus_InvalidTransition_ThrowsException() {
        // Arrange: Hiện tại là DRAFT nhưng muốn nhảy thẳng lên APPROVED (sai logic switch-case)
        grade.setStatusEnum(GradeStatus.READY);
        when(gradeRepository.findById(100L)).thenReturn(Optional.of(grade));
        when(messageUtil.getMessage(any())).thenReturn("Invalid status");

        // Act & Assert
        assertThrows(BadRequestException.class, () ->
                gradeService.updateSatus(100L, GradeStatus.APPROVED.getValue(), "user")
        );
    }
}


