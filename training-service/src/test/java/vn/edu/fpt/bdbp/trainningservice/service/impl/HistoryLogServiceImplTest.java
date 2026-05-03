package vn.edu.fpt.bdbp.trainningservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.trainningservice.client.UserHistoryClient;
import vn.edu.fpt.bdbp.trainningservice.dto.UserHistoryLogRequest;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class HistoryLogServiceImplTest {

    @Mock
    private UserHistoryClient userHistoryClient;

    @InjectMocks
    private HistoryLogServiceImpl historyLogService;


    @Test
    void log_Success_ShouldCallClient() {

        when(userHistoryClient.log(any(UserHistoryLogRequest.class))).thenReturn(null);

        assertDoesNotThrow(() ->
                historyLogService.log("nga_admin", "CREATE", "Create new class", true, "Success")
        );

        verify(userHistoryClient, times(1)).log(any(UserHistoryLogRequest.class));
    }

    @Test
    void log_Exception_ShouldHandleError() {
        doThrow(new RuntimeException("Connection failed"))
                .when(userHistoryClient).log(any(UserHistoryLogRequest.class));


        assertDoesNotThrow(() ->
                historyLogService.log("nga_admin", "CREATE", "Test error path", false, "Fail")
        );

        verify(userHistoryClient, times(1)).log(any(UserHistoryLogRequest.class));
    }
}