package vn.edu.fpt.bdbp.trainningservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.repository.SubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SubjectServiceImplTest {

    @Mock
    private SubjectRepository repository;

    @Mock
    private MessageUtil messageUtil;

    @InjectMocks
    private SubjectServiceImpl subjectService;

    private Subject subject;
    private SubjectRequest request;

    @BeforeEach
    void setUp() {
        subject = new Subject();
        subject.setId(1L);
        subject.setName("Java Programming");
        subject.setDescription("Core Java");

        request = new SubjectRequest();
        request.setName("Java Programming");
        request.setDescription("Core Java");
    }

    @Test
    void create_ShouldReturnSavedSubject() {
        when(repository.save(any(Subject.class))).thenReturn(subject);

        Subject created = subjectService.create(request);

        assertNotNull(created);
        assertEquals(request.getName(), created.getName());
        verify(repository, times(1)).save(any(Subject.class));
    }

    @Test
    void update_ExistingId_ShouldReturnUpdatedSubject() {
        when(repository.findById(1L)).thenReturn(Optional.of(subject));
        when(repository.save(any(Subject.class))).thenReturn(subject);

        Subject updated = subjectService.update(1L, request);

        assertNotNull(updated);
        verify(repository).save(any(Subject.class));
    }

    @Test
    void findById_InvalidId_ShouldThrowException() {
        when(repository.findById(1L)).thenReturn(Optional.empty());
        when(messageUtil.getMessage(any())).thenReturn("Not found");

        assertThrows(BadRequestException.class, () -> subjectService.findById(1L));
    }

    @Test
    void delete_ExistingId_ShouldCallDelete() {
        when(repository.findById(1L)).thenReturn(Optional.of(subject));

        subjectService.delete(1L);

        verify(repository, times(1)).delete(subject);
    }
}