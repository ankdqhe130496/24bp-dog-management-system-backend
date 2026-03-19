package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.client.UserHistoryClient;
import vn.edu.fpt.bdbp.trainningservice.dto.*;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.entity.SemesterSubject;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.SemesterService;
import vn.edu.fpt.bdbp.trainningservice.service.SemesterSubjectService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_TRAINING_SEMESTER)
@RequiredArgsConstructor
public class SemesterController {

    private final SemesterService semesterService;
    private final HistoryLogService historyClient;
    private final SemesterSubjectService semesterSubjectService;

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

    @GetMapping("/{semesterId}/majors")
    public ResponseEntity<ApiResponse<List<MajorResponse>>> getMajorsBySemester(
            @PathVariable Long semesterId
    ) {
        List<Major> majors = semesterSubjectService.getMajorsBySemesterId(semesterId);
        return ResponseEntity.ok(ApiResponse.success(majors.stream().map(Mapper::toMajorResponse).toList()));
    }

    @PostMapping("/{semesterId}/majors")
    public ResponseEntity<ApiResponse<String>> addMajors(
            @PathVariable Long semesterId,
            @RequestBody List<Long> majorIds
    ) {
        semesterSubjectService.addMajorsToSemester(semesterId, majorIds);
        return ResponseEntity.ok(ApiResponse.success("Majors added to semester"));
    }

    @PostMapping("/{semesterId}/majors/{majorId}/subjects")
    public ResponseEntity<ApiResponse<String>> addSubjects(
            @PathVariable Long semesterId,
            @PathVariable Long majorId,
            @RequestBody List<Long> subjectIds
    ) {
        semesterSubjectService.addSubjectsToMajor(semesterId, majorId, subjectIds);
        return ResponseEntity.ok(ApiResponse.success("Subjects added to major"));
    }

    @GetMapping("/{semesterId}/majors/{majorId}/subjects")
    public ResponseEntity<ApiResponse<List<SubjectResponse>>> getSubjects(
            @PathVariable Long semesterId,
            @PathVariable Long majorId
    ) {
        List<Subject> subjects = semesterSubjectService.getSubjectsIncludingCommon(semesterId, majorId);
        return ResponseEntity.ok(ApiResponse.success(subjects.stream().map(Mapper::toSubjectResponse).toList()));
    }

    @PostMapping("/{semesterId}/subjects")
    public ResponseEntity<ApiResponse<String>> addCommonSubjects(
            @PathVariable Long semesterId,
            @RequestBody List<Long> subjectIds
    ) {
        semesterSubjectService.addCommonSubjectsToSemester(semesterId, subjectIds);
        return ResponseEntity.ok(ApiResponse.success("Common subjects added"));
    }

    @GetMapping("/{semesterId}/subjects")
    public ResponseEntity<ApiResponse<List<SubjectResponse>>> getSubjectsBySemeterId(
            @PathVariable Long semesterId
    ) {
        List<Subject> subjects = semesterSubjectService.getSubjectsBySemesterId(semesterId);
        return ResponseEntity.ok(ApiResponse.success(subjects.stream().map(Mapper::toSubjectResponse).toList()));
    }
}