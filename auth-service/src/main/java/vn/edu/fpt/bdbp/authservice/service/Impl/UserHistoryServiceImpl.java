package vn.edu.fpt.bdbp.authservice.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryResponse;
import vn.edu.fpt.bdbp.authservice.entity.UserHistoryEntity;
import vn.edu.fpt.bdbp.authservice.repository.UserHistoryRepository;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 15/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 15/03/2026
 *
 *
 */
@Service
@RequiredArgsConstructor
public class UserHistoryServiceImpl implements UserHistoryService {

    private final UserHistoryRepository repository;

    @Override
    public void log(UserHistoryLogRequest request) {

        UserHistoryEntity history = UserHistoryEntity.builder()
                .username(request.getUsername())
                .action(request.getAction())
                .description(request.getDescription())
                .status(request.getStatus())
                .message(request.getMessage())
                .createdAt(LocalDateTime.now(ZoneOffset.UTC))
                .build();

        repository.save(history);
    }

    @Override
    public void log(String username, String action, String description, Boolean status, String message) {
        UserHistoryLogRequest logRequest = new UserHistoryLogRequest();

        logRequest.setUsername(username);
        logRequest.setAction(action);
        logRequest.setDescription(description);
        logRequest.setStatus(status);
        logRequest.setMessage(message);

        log(logRequest);
    }

    @Override
    public Page<UserHistoryResponse> getList(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdAt").descending()
        );

        return repository.findAll(pageable)
                .map(entity -> UserHistoryResponse.builder()
                        .id(entity.getId())
                        .username(entity.getUsername())
                        .action(entity.getAction())
                        .description(entity.getDescription())
                        .status(entity.getStatus())
                        .message(entity.getMessage())
                        .createdAt(entity.getCreatedAt())
                        .build());
    }
}