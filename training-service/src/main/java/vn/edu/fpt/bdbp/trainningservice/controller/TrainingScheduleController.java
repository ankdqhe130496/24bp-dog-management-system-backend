package vn.edu.fpt.bdbp.trainningservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.TrainingSchedule;
import vn.edu.fpt.bdbp.trainningservice.service.TrainingScheduleService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/training-schedules")
@RequiredArgsConstructor
public class TrainingScheduleController {
    private final TrainingScheduleService service;

    @PostMapping
    @PreAuthorize("hasAuthority('TRAINING_SCHEDULE_CREATE')")
    public ResponseEntity<ApiResponse<TrainingSchedule>> create(@RequestBody TrainingSchedule schedule) {
        return ResponseEntity.ok(ApiResponse.success(service.create(schedule)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('TRAINING_SCHEDULE_VIEW')")
    public ResponseEntity<ApiResponse<List<TrainingSchedule>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.getAll()));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAuthority('TRAINING_SCHEDULE_UPDATE')")
    public ResponseEntity<ApiResponse<TrainingSchedule>> updateStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(ApiResponse.success(service.updateStatus(id, status)));
    }
}