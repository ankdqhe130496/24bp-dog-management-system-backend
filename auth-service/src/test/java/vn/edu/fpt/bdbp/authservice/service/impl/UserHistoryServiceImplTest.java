package vn.edu.fpt.bdbp.authservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryResponse;
import vn.edu.fpt.bdbp.authservice.entity.UserHistoryEntity;
import vn.edu.fpt.bdbp.authservice.repository.UserHistoryRepository;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserHistoryServiceImplTest {

    @Mock
    private UserHistoryRepository repository;

    @InjectMocks
    private UserHistoryServiceImpl userHistoryService;

    private UserHistoryLogRequest logRequest;

    @BeforeEach
    void setUp() {
        logRequest = new UserHistoryLogRequest();
        logRequest.setUsername("admin");
        logRequest.setAction("LOGIN");
        logRequest.setDescription("User login");
        logRequest.setStatus(true);
        logRequest.setMessage("Success");
    }

    @Test
    void log_WithRequest_ShouldSaveEntity() {
        userHistoryService.log(logRequest);

        verify(repository, times(1)).save(any(UserHistoryEntity.class));
    }

    @Test
    void log_WithParameters_ShouldCallOverloadMethod() {
        userHistoryService.log("testuser", "CREATE", "Create user", true, "OK");

        verify(repository, times(1)).save(any(UserHistoryEntity.class));
    }

    @Test
    void getList_ShouldReturnPagedResponse() {
        UserHistoryEntity entity = UserHistoryEntity.builder()
                .id(1L)
                .username("admin")
                .action("LOGIN")
                .status(true)
                .createdAt(LocalDateTime.now())
                .build();

        Page<UserHistoryEntity> page = new PageImpl<>(List.of(entity));
        when(repository.findAll(any(PageRequest.class))).thenReturn(page);

        Page<UserHistoryResponse> result = userHistoryService.getList(0, 10);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getUsername()).isEqualTo("admin");
    }

    @Test
    void getList_EmptyPage_ShouldReturnEmpty() {
        when(repository.findAll(any(PageRequest.class))).thenReturn(Page.empty());

        Page<UserHistoryResponse> result = userHistoryService.getList(0, 10);

        assertThat(result.getContent()).isEmpty();
    }

    @Test
    void log_VerifyDataMapping() {
        // Test xem dữ liệu từ Request có được map đúng vào Entity trước khi save không
        userHistoryService.log(logRequest);

        verify(repository).save(argThat(entity ->
                entity.getUsername().equals("admin") &&
                        entity.getAction().equals("LOGIN") &&
                        entity.getStatus().equals(true)
        ));
    }
}