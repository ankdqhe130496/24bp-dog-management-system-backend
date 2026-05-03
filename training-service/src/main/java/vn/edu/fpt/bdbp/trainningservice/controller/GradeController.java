package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.Range;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.client.DogServiceClient;
import vn.edu.fpt.bdbp.trainningservice.dto.CreateGradeBatchRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.GradeDetailResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.GradeResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.Grade;
import vn.edu.fpt.bdbp.trainningservice.entity.GradeDetail;
import vn.edu.fpt.bdbp.trainningservice.service.GradeService;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.util.*;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_TRAINING_GRADE)
@RequiredArgsConstructor
public class GradeController {

    private final GradeService gradeService;
    private final HistoryLogService userHistoryClient;
    private final MessageUtil messageUtil;
    private final DogServiceClient dogServiceClient;

    @PostMapping()
    @PreAuthorize("hasAuthority('GRADE_CREATE')")
    public ResponseEntity<ApiResponse<String>> createGrades(
            @RequestBody CreateGradeBatchRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = TrainingServiceUtil.getUsername(httpRequest);
        gradeService.createGrades(
                request.getDogs(),
                request.getMajorId(),
                request.getSemesterId(),
                username
        );
        userHistoryClient.log(
                username,
                "CREATE_GRADE",
                messageUtil.getMessage(MessageConstants.GRADE_CREATE_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.GRADE_CREATE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.GRADE_CREATE_SUCCESS)));
    }

    // 1. API Cập nhật điểm lẻ
    @PutMapping("/scores/{scoreId}")
    @PreAuthorize("hasAuthority('SCORE_UPDATE')")
    public ResponseEntity<ApiResponse<String>> updateScore(
            @PathVariable Long scoreId,
            @RequestBody Double newValue,
            HttpServletRequest httpRequest
    ) {
        String username = TrainingServiceUtil.getUsername(httpRequest);
        gradeService.updateScore(scoreId, newValue);

        userHistoryClient.log(
                username,
                "UPDATE_SCORE",
                "Cập nhật điểm thành phần",
                true,
                "Cập nhật thành công điểm ID: " + scoreId);

        return ResponseEntity.ok(ApiResponse.success("Cập nhật điểm thành công"));
    }

    // 2. API Xuất file Excel cho từng con chó
    @GetMapping("/{gradeId}/export")
    @PreAuthorize("hasAuthority('GRADE_VIEW')")
    public ResponseEntity<byte[]> exportIndividual(@PathVariable Long gradeId) {
        byte[] excelData = gradeService.exportIndividualGrade(gradeId);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=PhieuDiem_" + gradeId + ".xlsx")
                .contentType(org.springframework.http.MediaType.APPLICATION_OCTET_STREAM)
                .body(excelData);
    }

    // 3. API Xuất bảng điểm tổng hợp theo chuyên ngành
    @GetMapping("/semester/{semesterId}/major/{majorId}/export")
    @PreAuthorize("hasAuthority('GRADE_VIEW')")
    public ResponseEntity<byte[]> exportMajor(
            @PathVariable Long semesterId,
            @PathVariable Long majorId
    ) {
        byte[] excelData = gradeService.exportMajorGrades(semesterId, majorId);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=BangDiemTongHop.xlsx")
                .contentType(org.springframework.http.MediaType.APPLICATION_OCTET_STREAM)
                .body(excelData);
    }

    // API Lấy danh sách điểm đã duyệt (Có hỗ trợ lọc Kì và Chuyên ngành)
    @GetMapping()
    @PreAuthorize("hasAuthority('GRADE_VIEW')")
    public ResponseEntity<ApiResponse<Page<GradeResponse>>> getApprovedGrades(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long semesterId,
            @RequestParam(required = false) Long majorId
    ) {
        Page<Grade> gradeList = gradeService.findByStatus(GradeStatus.APPROVED.getValue(), search, semesterId, majorId, page, size);
        return ResponseEntity.ok(ApiResponse.success(gradeList.map(Mapper::toGradeResponse)));
    }

    @GetMapping("/requests")
    @PreAuthorize("hasAuthority('GRADE_REQUEST_VIEW')")
    public ResponseEntity<ApiResponse<Page<GradeResponse>>> getGrades(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String search

    ) {
        Page<Grade> gradeList = gradeService.getAllGrades(status, search, page, size);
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
        userHistoryClient.log(
                username,
                "GRADE_REQUEST_CONFIRM",
                messageUtil.getMessage(MessageConstants.GRADE_REQUEST_CONFIRM_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.GRADE_REQUEST_CONFIRM_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.GRADE_REQUEST_CONFIRM_SUCCESS)));
    }

    @PatchMapping("/{gradeId}/approve")
    @PreAuthorize("hasAuthority('GRADE_REQUEST_APPROVE')")
    public ResponseEntity<ApiResponse<String>> approve(
            @PathVariable Long gradeId,
            HttpServletRequest httpRequest
    ) {
        String username = TrainingServiceUtil.getUsername(httpRequest);

        gradeService.updateSatus(gradeId, GradeStatus.APPROVED.getValue(), username);

        try {
            Grade grade = gradeService.getGradeById(gradeId);
            String majorName = grade.getMajor().getName();
            String dogCode = grade.getDogCode();
            dogServiceClient.syncDogMajorAndStatus(dogCode, majorName, 5L);
        } catch (Exception ignored) {
        }
        userHistoryClient.log(
                username,
                "GRADE_REQUEST_APPROVE",
                messageUtil.getMessage(MessageConstants.GRADE_REQUEST_APPROVE_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.GRADE_REQUEST_APPROVE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.GRADE_REQUEST_APPROVE_SUCCESS)));
    }

    @PatchMapping("/{gradeId}/reject")
    @PreAuthorize("hasAuthority('GRADE_REQUEST_REJECT')")
    public ResponseEntity<ApiResponse<String>> reject(
            @PathVariable Long gradeId,
            HttpServletRequest httpRequest
    ) {
        String username = TrainingServiceUtil.getUsername(httpRequest);
        gradeService.updateSatus(gradeId, GradeStatus.REJECTED.getValue(), username);
        userHistoryClient.log(
                username,
                "GRADE_REQUEST_REJECT",
                messageUtil.getMessage(MessageConstants.GRADE_REQUEST_REJECT_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.GRADE_REQUEST_REJECT_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.GRADE_REQUEST_REJECT_SUCCESS)));
    }

    @PostMapping("/{gradeId}/subjects/{subjectId}/components/{componentWeightId}/scores")
    @PreAuthorize("hasAuthority('SCORE_CREATE')")
    public ResponseEntity<ApiResponse<String>> addScore(
            @PathVariable Long gradeId,
            @PathVariable Long subjectId,
            @PathVariable Long componentWeightId,
            @RequestBody @Range(min = 0, max = 10, message = "{score.value.range}") Double value,
            HttpServletRequest httpRequest
    ) {

        String username = TrainingServiceUtil.getUsername(httpRequest);
        gradeService.addScore(gradeId, subjectId, componentWeightId, value);

        userHistoryClient.log(
                username,
                "ADD_SCORE",
                messageUtil.getMessage(MessageConstants.SCORE_ADD_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SCORE_ADD_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.SCORE_ADD_SUCCESS)));
    }
}