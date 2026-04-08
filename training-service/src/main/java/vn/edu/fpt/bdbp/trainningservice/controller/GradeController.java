package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;
import vn.edu.fpt.bdbp.common.constants.MessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.CreateGradeBatchRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.GradeDetailResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.GradeResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.Grade;
import vn.edu.fpt.bdbp.trainningservice.entity.GradeDetail;
import vn.edu.fpt.bdbp.trainningservice.service.GradeService;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.util.GradeStatus;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

import java.util.List;

/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
@RestController
@RequestMapping(ApiConstants.API_TRAINING_GRADE)
@RequiredArgsConstructor
public class GradeController {

    private final GradeService gradeService;
    private final HistoryLogService userHistoryClient;

    @PostMapping()
    @PreAuthorize("hasAuthority('GRADE_CREATE')")
    public ResponseEntity<ApiResponse<String>> createGrades(
            @RequestBody CreateGradeBatchRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);

        gradeService.createGrades(
                request.getDogs(),
                request.getMajorId(),
                request.getSemesterId(),
                username
        );
        userHistoryClient.log(username, "CREATE_GRADE", "Tạo bảng điểm hàng loạt", true, "SUCCESS");
        return ResponseEntity.ok(ApiResponse.success("Tạo bảng điểm thành công"));
    }

    @GetMapping("/requests")
    @PreAuthorize("hasAuthority('GRADE_REQUEST_VIEW')")
    public ResponseEntity<ApiResponse<Page<GradeResponse>>> getGrades(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<Grade> gradeList = gradeService.getAllGrades(page, size);
        return ResponseEntity.ok(ApiResponse.success(gradeList.map(Mapper::toGradeResponse)));
    }

    @GetMapping()
    @PreAuthorize("hasAuthority('GRADE_VIEW')")
    public ResponseEntity<ApiResponse<Page<GradeResponse>>> getApprovedGrades(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<Grade> gradeList = gradeService.findByStatus(GradeStatus.APPROVED.getValue(), page, size);
        return ResponseEntity.ok(ApiResponse.success(gradeList.map(Mapper::toGradeResponse)));
    }

    @GetMapping("/{gradeId}")
    @PreAuthorize("hasAuthority('GRADE_VIEW')")
    public ResponseEntity<ApiResponse<List<GradeDetailResponse>>> getDetail(
            @PathVariable Long gradeId
    ) {
        List<GradeDetail> detailList = gradeService.getDetailByGradeId(gradeId);
        return ResponseEntity.ok(ApiResponse.success(detailList.stream().map(Mapper::toDetailResponse).toList()));
    }

    @PatchMapping("/{gradeId}/confirm")
    @PreAuthorize("hasAuthority('GRADE_REQUEST_CONFIRM')")
    public ResponseEntity<ApiResponse<String>> confirm(
            @PathVariable Long gradeId,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        gradeService.updateSatus(gradeId, GradeStatus.CONFIRMED.getValue(), username);
        return ResponseEntity.ok(ApiResponse.success("SUCCESS"));
    }

    @PatchMapping("/{gradeId}/approve")
    @PreAuthorize("hasAuthority('GRADE_REQUEST_APPROVE')")
    public ResponseEntity<ApiResponse<String>> approve(
            @PathVariable Long gradeId,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        gradeService.updateSatus(gradeId, GradeStatus.APPROVED.getValue(), username);
        return ResponseEntity.ok(ApiResponse.success("SUCCESS"));
    }

    @PatchMapping("/{gradeId}/reject")
    @PreAuthorize("hasAuthority('GRADE_REQUEST_REJECT')")
    public ResponseEntity<ApiResponse<String>> reject(
            @PathVariable Long gradeId,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        gradeService.updateSatus(gradeId, GradeStatus.REJECTED.getValue(), username);
        return ResponseEntity.ok(ApiResponse.success("SUCCESS"));
    }

    @PostMapping("/{gradeId}/subjects/{subjectId}/components/{componentWeightId}/scores")
    @PreAuthorize("hasAuthority('SCORE_CREATE')")
    public ResponseEntity<ApiResponse<String>> addScore(
            @PathVariable Long gradeId,
            @PathVariable Long subjectId,
            @PathVariable Long componentWeightId,
            @RequestBody Double value,
            HttpServletRequest httpRequest
    ) {

        String username = httpRequest.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);

        gradeService.addScore(
                gradeId,
                subjectId,
                componentWeightId,
                value
        );

        userHistoryClient.log(username, "ADD_SCORE", "Thêm điểm", true, "SUCCESS");
        return ResponseEntity.ok(ApiResponse.success("Thêm điểm thành công"));
    }

    @GetMapping("/{gradeId}/subjects/{subjectId}/average")
    @PreAuthorize("hasAuthority('GRADE_VIEW') AND hasAuthority('SUBJECT_VIEW')")
    public ResponseEntity<ApiResponse<Double>> calculateAverage(
            @PathVariable Long gradeId,
            @PathVariable Long subjectId,
            HttpServletRequest httpRequest
    ) {

        String username = httpRequest.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        Double avg = gradeService.calculateAverage(gradeId, subjectId);
        userHistoryClient.log(username, "CALCULATE_AVG", "Tính điểm trung bình", true, "SUCCESS");
        return ResponseEntity.ok(ApiResponse.success(avg));
    }

}