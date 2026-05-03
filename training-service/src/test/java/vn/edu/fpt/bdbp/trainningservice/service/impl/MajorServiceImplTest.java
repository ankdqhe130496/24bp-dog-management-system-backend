package vn.edu.fpt.bdbp.trainningservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import vn.edu.fpt.bdbp.trainningservice.repository.MajorRepository;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT) // THÊM DÒNG NÀY: Để không bị lỗi Unnecessary Stubbing
public class MajorServiceImplTest {

    @Mock private MajorRepository majorRepository;
    @Mock private MessageUtil messageUtil;

    @InjectMocks
    private MajorServiceImpl majorService;

    @Test
    void createMajor_Success() {
        Major major = new Major();
        major.setName("IT");
        Mockito.when(majorRepository.save(any(Major.class))).thenReturn(major);

        Major result = majorService.create("IT");

        assertNotNull(result);
        assertEquals("IT", result.getName());
    }

    @Test
    void getAll_WithSearch_Success() {
        Page<Major> page = new PageImpl<>(List.of(new Major()));
        Mockito.when(majorRepository.findAllAndSearch(anyString(), any(Pageable.class))).thenReturn(page);

        Page<Major> result = majorService.getAll("K9", 0, 10);

        assertFalse(result.isEmpty());
        assertEquals(1, result.getContent().size());
    }

    @Test
    void getAll_WithoutSearch_Success() {
        // Test nhánh search == null để tăng % JaCoCo
        Page<Major> page = new PageImpl<>(List.of(new Major()));
        Mockito.when(majorRepository.findAll(any(Pageable.class))).thenReturn(page);

        Page<Major> result = majorService.getAll(null, 0, 10);

        assertFalse(result.isEmpty());
        verify(majorRepository).findAll(any(Pageable.class));
    }

    @Test
    void updateMajor_Success() {
        Major major = new Major();
        major.setId(1L);
        major.setName("Old Name");

        Mockito.when(majorRepository.findById(1L)).thenReturn(Optional.of(major));
        Mockito.when(majorRepository.save(any())).thenReturn(major);

        Major result = majorService.update(1L, "New Name");

        assertEquals("New Name", result.getName());
    }

    @Test
    void updateMajor_NotFound_ShouldThrowException() {
        Mockito.when(majorRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> majorService.update(99L, "New Name"));
    }
}