package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.client.UserHistoryClient;
import vn.edu.fpt.bdbp.trainningservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class HistoryLogServiceImpl implements HistoryLogService {

    private final UserHistoryClient userHistoryClient;

    @Override
    public void log(String username, String action, String desc, Boolean success, String message) {
        try {
            userHistoryClient.log(
                    new UserHistoryLogRequest(username, action, desc, success, message)
            );
        } catch (Exception ex) {
            log.error("Failed to log history | user={} | action={} | error={}",
                    username, action, ex.getMessage());
        }
    }
}