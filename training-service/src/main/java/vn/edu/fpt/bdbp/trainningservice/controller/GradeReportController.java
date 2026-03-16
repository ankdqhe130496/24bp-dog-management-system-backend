package vn.edu.fpt.bdbp.trainningservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.GradeReport;
import vn.edu.fpt.bdbp.trainningservice.service.GradeReportService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/grade-reports")
@RequiredArgsConstructor
public class GradeReportController {

    private final GradeReportService gradeReportService;

    @PostMapping
    @PreAuthorize("hasAuthority('GRADE_REPORT_CREATE')")
    public ResponseEntity<ApiResponse<GradeReport>> create(@RequestBody GradeReport gradeReport) {
        return ResponseEntity.ok(ApiResponse.success(gradeReportService.create(gradeReport)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('GRADE_REPORT_VIEW')")
    public ResponseEntity<ApiResponse<List<GradeReport>>> getAll(@RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(ApiResponse.success(gradeReportService.getAll(keyword)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('GRADE_REPORT_VIEW')")
    public ResponseEntity<ApiResponse<GradeReport>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(gradeReportService.getById(id)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('GRADE_REPORT_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        gradeReportService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}