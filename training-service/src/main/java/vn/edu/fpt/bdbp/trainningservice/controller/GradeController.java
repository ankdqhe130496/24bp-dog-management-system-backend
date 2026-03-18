package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.client.UserHistoryClient;
import vn.edu.fpt.bdbp.trainningservice.dto.AddScoreRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.CreateGradeRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Grade;
import vn.edu.fpt.bdbp.trainningservice.service.GradeService;
/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
@RestController
@RequestMapping(CommonConstants.API_TRAINING_GRADE)
@RequiredArgsConstructor
public class GradeController {

    private final GradeService gradeService;
    private final UserHistoryClient userHistoryClient;

    @PostMapping
    public ResponseEntity<ApiResponse<String>> createGrade(
            @RequestBody CreateGradeRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        gradeService.createGrade(request.getDogCode(),request.getSemesterId());
        userHistoryClient.log(new UserHistoryLogRequest(username, "CREATE_GRADE", "Tạo bảng điểm", true, "SUCCESS" ));
        return ResponseEntity.ok(ApiResponse.success("Tạo bảng điểm thành công"));
    }

    @PostMapping("/{gradeId}/scores")
    public ResponseEntity<ApiResponse<String>> addScore(
            @PathVariable Long gradeId,
            @RequestBody AddScoreRequest request,
            HttpServletRequest httpRequest
    ) {

        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);

        gradeService.addScore(
                gradeId,
                request.getSubjectId(),
                request.getComponentId(),
                request.getValue()
        );

        userHistoryClient.log(new UserHistoryLogRequest(
                username, "ADD_SCORE", "Thêm điểm", true, "SUCCESS"
        ));

        return ResponseEntity.ok(ApiResponse.success("Thêm điểm thành công"));
    }

    @GetMapping("/{gradeId}/subjects/{subjectId}/average")
    public ResponseEntity<ApiResponse<Double>> calculateAverage(
            @PathVariable Long gradeId,
            @PathVariable Long subjectId,
            HttpServletRequest httpRequest
    ) {

        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);

        Double avg = gradeService.calculateAverage(gradeId, subjectId);

        userHistoryClient.log(new UserHistoryLogRequest(
                username, "CALCULATE_AVG", "Tính điểm trung bình", true, "SUCCESS"
        ));

        return ResponseEntity.ok(ApiResponse.success(avg));
    }

}