package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.client.UserHistoryClient;
import vn.edu.fpt.bdbp.trainningservice.dto.CreateSemesterSubjectRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SemesterSubjectBatchRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.SemesterSubject;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.SemesterSubjectService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

import java.util.Map;

@RestController
@RequestMapping(CommonConstants.API_TRAINING_SEMESTER_SUBJECT)
@RequiredArgsConstructor
public class SemesterSubjectController {

    private final SemesterSubjectService service;
    private final HistoryLogService historyClient;

    @PostMapping
    public ResponseEntity<ApiResponse<String>> create(
            @Valid @RequestBody SemesterSubjectBatchRequest request,
            HttpServletRequest http) {

        String username = http.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        service.addBatch(request);
        historyClient.log(username, "CREATE_SEMESTER_SUBJECT", "Gán môn vào kỳ", true, "SUCCESS");
        return ResponseEntity.ok(ApiResponse.success("SUCCESS"));
    }
}