package vn.edu.fpt.bdbp.authservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryResponse;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;

@RestController
@RequestMapping(ApiConstants.API_USER_HISTORY)
@RequiredArgsConstructor
public class UserHistoryController {

    private final UserHistoryService service;
    private final MessageUtil messageUtil;
    @PostMapping("/log")
    public ResponseEntity<ApiResponse<String>> log(
            @Valid @RequestBody UserHistoryLogRequest request
    ) {
        service.log(request);
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.HISTORY_LOG_SUCCESS)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<UserHistoryResponse>>> getList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(ApiResponse.success(service.getList(page, size)));
    }
}