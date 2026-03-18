package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.client.UserHistoryClient;
import vn.edu.fpt.bdbp.trainningservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.ScoreComponent;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.ScoreComponentService;

@RestController
@RequestMapping(CommonConstants.API_TRAINING_COMPONENT)
@RequiredArgsConstructor
public class ScoreComponentController {

    private final ScoreComponentService service;
    private final HistoryLogService historyClient;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> create(@RequestBody ScoreComponent request,
                                                 HttpServletRequest http) {

        String username = http.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        ScoreComponent c = service.create(request.getName());
        historyClient.log(username, "CREATE_COMPONENT", "Tạo thành phần điểm", true, "SUCCESS");
        return ResponseEntity.ok(ApiResponse.success(c));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.getAll()));
    }
}