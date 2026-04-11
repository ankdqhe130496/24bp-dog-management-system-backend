package vn.edu.fpt.bdbp.authservice.service;

import org.springframework.data.domain.Page;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryResponse;

public interface UserHistoryService {
    void log(UserHistoryLogRequest request);
    void log(String username, String action, String description,Boolean status, String message);
    Page<UserHistoryResponse> getList(int page, int size);
}
