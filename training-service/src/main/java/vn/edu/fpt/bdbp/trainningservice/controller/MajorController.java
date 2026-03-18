package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.client.UserHistoryClient;
import vn.edu.fpt.bdbp.trainningservice.dto.MajorResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.MajorService;

@RestController
@RequestMapping(CommonConstants.API_TRAINING_MAJOR)
@RequiredArgsConstructor
public class MajorController {

    private final MajorService service;
    private final HistoryLogService historyClient;

    @PostMapping
    public ResponseEntity<ApiResponse<Major>> create(@RequestBody Major request,
                                                             HttpServletRequest http) {

        String username = http.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        Major m = service.create(request.getName());
        historyClient.log(username, "CREATE_MAJOR", "Tạo chuyên ngành", true, "SUCCESS");
        return ResponseEntity.ok(ApiResponse.success(m));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.getAll())
        );
    }
}