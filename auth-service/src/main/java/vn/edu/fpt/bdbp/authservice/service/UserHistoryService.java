package vn.edu.fpt.bdbp.authservice.service;

import org.springframework.data.domain.Page;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryResponse;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 15/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 15/03/2026
 *
 *
 */
public interface UserHistoryService {
    void log(UserHistoryLogRequest request);

    Page<UserHistoryResponse> getList(int page, int size);
}
