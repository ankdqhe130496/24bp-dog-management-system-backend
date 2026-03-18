package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.client.UserHistoryClient;
import vn.edu.fpt.bdbp.trainningservice.dto.SemesterRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SemesterResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.SemesterService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_TRAINING_SEMESTER)
@RequiredArgsConstructor
public class SemesterController {

    private final SemesterService semesterService;
    private final HistoryLogService historyClient;

    @PostMapping
    public ResponseEntity<ApiResponse<SemesterResponse>> create(@RequestBody SemesterRequest request,
                                                 HttpServletRequest http) {

        String username = http.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        Semester s = semesterService.create(
                request.getName(),
                request.getStartDate(),
                request.getEndDate()
        );
        historyClient.log(username, "CREATE_SEMESTER", "Tạo kỳ học", true, "SUCCESS");
        return ResponseEntity.ok(ApiResponse.success(Mapper.toSemesterResponse(s)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SemesterResponse>>> getAll() {

        return ResponseEntity.ok(ApiResponse.success(semesterService.getAll().stream().map(Mapper::toSemesterResponse).toList()));
    }
}