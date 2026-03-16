package vn.edu.fpt.bdbp.authservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserHistoryResponse;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/user-histories")
@RequiredArgsConstructor
public class UserHistoryController {

    private final UserHistoryService service;

    @PostMapping("/log")
    public ResponseEntity<ApiResponse<String>> log(
            @RequestBody UserHistoryLogRequest request
    ) {

        service.log(request);

        return ResponseEntity.ok(
                ApiResponse.success("Log success")
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<UserHistoryResponse>>> getList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        return ResponseEntity.ok(
                ApiResponse.success(service.getList(page, size))
        );
    }
}