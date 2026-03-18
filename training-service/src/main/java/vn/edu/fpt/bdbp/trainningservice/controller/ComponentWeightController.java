package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.client.UserHistoryClient;
import vn.edu.fpt.bdbp.trainningservice.dto.CreateComponentWeightRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.ComponentWeight;
import vn.edu.fpt.bdbp.trainningservice.service.ComponentWeightService;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

import java.util.Map;

@RestController
@RequestMapping(CommonConstants.API_TRAINING_COMPONENT_WEIGHT)
@RequiredArgsConstructor
public class ComponentWeightController {

    private final ComponentWeightService service;
    private final HistoryLogService historyClient;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> create(
            @Valid @RequestBody CreateComponentWeightRequest req,
            HttpServletRequest http) {

        String username = http.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);

        ComponentWeight w = service.create(
                req.getSemesterId(),
                req.getComponentId(),
                req.getWeight()
        );

        historyClient.log(username, "CREATE_WEIGHT", "Tạo trọng số", true, "SUCCESS");

        return ResponseEntity.ok(
                ApiResponse.success(Mapper.toWeightResponse(w))
        );
    }

    @GetMapping("/semester/{semesterId}")
    public ResponseEntity<ApiResponse<?>> getBySemester(@PathVariable Long semesterId) {
        return ResponseEntity.ok(ApiResponse.success(service.getBySemester(semesterId)));
    }
}