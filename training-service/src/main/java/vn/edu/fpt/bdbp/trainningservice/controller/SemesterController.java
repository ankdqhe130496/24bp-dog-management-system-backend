package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.*;
import vn.edu.fpt.bdbp.trainningservice.entity.*;
import vn.edu.fpt.bdbp.trainningservice.service.*;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;
import vn.edu.fpt.bdbp.trainningservice.util.TrainingServiceUtil;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_TRAINING_SEMESTER)
@RequiredArgsConstructor
public class SemesterController {

    private final SemesterService semesterService;
    private final HistoryLogService historyClient;
    private final SemesterSubjectService semesterSubjectService;
    private final GradeService gradeService;
    private final TimetableService timetableService;
    private final MessageUtil messageUtil;

    @PostMapping
    @PreAuthorize("hasAuthority('SEMESTER_CREATE')")
    public ResponseEntity<ApiResponse<SemesterResponse>> create(@RequestBody SemesterRequest request,
                                                 HttpServletRequest httpRequest) {

        String username = TrainingServiceUtil.getUsername(httpRequest);
        Semester s = semesterService.create(
                request.getName(),
                request.getStartDate(),
                request.getEndDate()
        );
        historyClient.log(
                username,
                "SEMESTER_CREATE",
                messageUtil.getMessage(MessageConstants.SEMESTER_CREATE_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SEMESTER_CREATE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(Mapper.toSemesterResponse(s)));
    }

    @PutMapping("/{semesterId}")
    @PreAuthorize("hasAuthority('SEMESTER_UPDATE')")
    public ResponseEntity<ApiResponse<SemesterResponse>> update(
            @PathVariable Long semesterId,
            @RequestBody SemesterRequest request,
            HttpServletRequest httpRequest) {

        String username = TrainingServiceUtil.getUsername(httpRequest);

        Semester s = semesterService.update(
                semesterId,
                request.getName(),
                request.getStartDate(),
                request.getEndDate()
        );

        historyClient.log(
                username,
                "SEMESTER_UPDATE",
                messageUtil.getMessage(MessageConstants.SEMESTER_UPDATE_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SEMESTER_UPDATE_SUCCESS));

        return ResponseEntity.ok(ApiResponse.success(Mapper.toSemesterResponse(s)));
    }

    @GetMapping("/{semesterId}")
    @PreAuthorize("hasAuthority('SEMESTER_VIEW')")
    public ResponseEntity<ApiResponse<SemesterResponse>> getById(
            @PathVariable Long semesterId
    ) {
        return ResponseEntity.ok(ApiResponse.success(Mapper.toSemesterResponse(semesterService.getById(semesterId))));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('SEMESTER_VIEW')")
    public ResponseEntity<ApiResponse<List<SemesterResponse>>> getAll() {

        return ResponseEntity.ok(ApiResponse.success(semesterService.getAll().stream().map(Mapper::toSemesterResponse).toList()));
    }

    @GetMapping("/{semesterId}/majors")
    @PreAuthorize("hasAuthority('SEMESTER_VIEW') AND hasAuthority('MAJOR_VIEW')")
    public ResponseEntity<ApiResponse<List<MajorResponse>>> getMajorsBySemester(
            @PathVariable Long semesterId
    ) {
        List<Major> majors = semesterSubjectService.getMajorsBySemesterId(semesterId);
        return ResponseEntity.ok(ApiResponse.success(majors.stream().map(Mapper::toMajorResponse).toList()));
    }

    @PostMapping("/{semesterId}/majors")
    @PreAuthorize("hasAuthority('MAJOR_ASSIGN') AND hasAuthority('SEMESTER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> addMajors(
            @PathVariable Long semesterId,
            @RequestBody List<Long> majorIds,
            HttpServletRequest httpRequest
    ) {
        String username = TrainingServiceUtil.getUsername(httpRequest);
        semesterSubjectService.addMajorsToSemester(semesterId, majorIds);
        historyClient.log(
                username,
                "SEMESTER_CREATE",
                messageUtil.getMessage(MessageConstants.SEMESTER_ADD_MAJOR_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SEMESTER_ADD_MAJOR_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.SEMESTER_ADD_MAJOR_SUCCESS)));
    }

    @PostMapping("/{semesterId}/majors/{majorId}/subjects")
    @PreAuthorize("hasAuthority('SUBJECT_ASSIGN') AND hasAuthority('SEMESTER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> addSubjects(
            @PathVariable Long semesterId,
            @PathVariable Long majorId,
            @RequestBody List<SubjectRequest> subjects,
            HttpServletRequest httpRequest
    ) {
        String username = TrainingServiceUtil.getUsername(httpRequest);
        semesterSubjectService.addSubjectsToMajor(semesterId, majorId, subjects);
        historyClient.log(
                username,
                "SUBJECT_ASSIGN",
                messageUtil.getMessage(MessageConstants.SEMESTER_MAJOR_ADD_SUBJECT_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SEMESTER_MAJOR_ADD_SUBJECT_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.SEMESTER_MAJOR_ADD_SUBJECT_SUCCESS)));
    }

    @GetMapping("/{semesterId}/majors/{majorId}/subjects")
    @PreAuthorize("hasAuthority('SEMESTER_VIEW') AND hasAuthority('MAJOR_VIEW') AND hasAuthority('SUBJECT_VIEW')")
    public ResponseEntity<ApiResponse<Page<SemesterSubjectResponse>>> getSubjects(
            @PathVariable Long semesterId,
            @PathVariable Long majorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<SemesterSubject> subjects = semesterSubjectService.getSubjectsIncludingCommon(semesterId, majorId, page, size);
        return ResponseEntity.ok(ApiResponse.success(subjects.map(Mapper::toSemesterSubjectResponse)));
    }

    @GetMapping("/{semesterId}/majors/{majorId}/subjects-dogs")
    @PreAuthorize("hasAuthority('SEMESTER_VIEW') AND hasAuthority('MAJOR_VIEW') AND hasAuthority('SCORE_VIEW')")
    public ResponseEntity<ApiResponse<List<SubjectWithDogsResponse>>> getSubjectsWithDogs(
            @PathVariable Long semesterId,
            @PathVariable Long majorId
    ) {
        return ResponseEntity.ok(ApiResponse.success(gradeService.getSubjectsWithDogs(semesterId, majorId)));
    }

    @PostMapping("/{semesterId}/subjects")
    @PreAuthorize("hasAuthority('SUBJECT_ASSIGN') AND hasAuthority('SEMESTER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> addCommonSubjects(
            @PathVariable Long semesterId,
            @RequestBody List<SubjectRequest> subjects,
            HttpServletRequest httpRequest
    ) {
        semesterSubjectService.addSubjectsToMajor(semesterId, null, subjects);
        String username = TrainingServiceUtil.getUsername(httpRequest);
        historyClient.log(
                username,
                "SUBJECT_ASSIGN",
                messageUtil.getMessage(MessageConstants.SEMESTER_ADD_SUBJECT_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SEMESTER_ADD_SUBJECT_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.SEMESTER_ADD_SUBJECT_SUCCESS)));
    }

    @GetMapping("/{semesterId}/subjects")
    @PreAuthorize("hasAuthority('SEMESTER_VIEW') AND hasAuthority('SUBJECT_VIEW')")
    public ResponseEntity<ApiResponse<Page<SemesterSubjectResponse>>> getSubjectsBySemesterId(
            @PathVariable Long semesterId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<SemesterSubject> subjects = semesterSubjectService.getSubjectsBySemesterId(semesterId, page, size);
        return ResponseEntity.ok(ApiResponse.success(subjects.map(Mapper::toSemesterSubjectResponse)));
    }

    @GetMapping("/{semesterId}/timetable")
    @PreAuthorize("hasAuthority('SEMESTER_VIEW') AND hasAuthority('TIMETABLE_VIEW') ")
    public ResponseEntity<ApiResponse<List<TimetableResponse>>> getTimetableBySemester(
            @PathVariable Long semesterId
    ) {
        List<TimetableResponse> response = timetableService.getBySemester(semesterId)
                .stream()
                .map(Mapper::toTimetableResponse)
                .sorted(Comparator.comparing(TimetableResponse::getDate)
                        .thenComparing(TimetableResponse::getSlotIndex))
                .toList();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping("/{semesterId}/timetable")
    @PreAuthorize("hasAuthority('TIMETABLE_CREATE') AND hasAuthority('SEMESTER_UPDATE')")
    public ResponseEntity<ApiResponse<TimetableResponse>> createTimetable(
            @PathVariable Long semesterId,
            @RequestBody TimetableRequest request,
            HttpServletRequest httpRequest
    ) {

        TimetableEntry entry = timetableService.create(semesterId, request);
        String username = TrainingServiceUtil.getUsername(httpRequest);
        historyClient.log(
                username,
                "TIMETABLE_CREATE",
                messageUtil.getMessage(MessageConstants.SEMESTER_TIMETABLE_CREATE_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SEMESTER_TIMETABLE_CREATE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(Mapper.toTimetableResponse(entry)));
    }

    @PostMapping("/{semesterId}/subjects/{subjectId}/syllabuses")
    @PreAuthorize("hasAuthority('SYLLABUS_ASSIGN') AND hasAuthority('SEMESTER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> selectSyllabus(
            @PathVariable Long semesterId,
            @PathVariable Long subjectId,
            @RequestBody Long syllabusId,
            HttpServletRequest httpRequest
    ) {
        semesterSubjectService.assignSyllabus(semesterId, subjectId, syllabusId);
        String username = TrainingServiceUtil.getUsername(httpRequest);
        historyClient.log(
                username,
                "SYLLABUS_ASSIGN",
                messageUtil.getMessage(MessageConstants.SEMESTER_SUBJECT_ASSIGN_SYLLABUS_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SEMESTER_SUBJECT_ASSIGN_SYLLABUS_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.SEMESTER_SUBJECT_ASSIGN_SYLLABUS_SUCCESS)));
    }

    @PostMapping(value = "/{semesterId}/subjects/{subjectId}/components/{componentId}/import-score", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAuthority('SCORE_CREATE') AND hasAuthority('SEMESTER_UPDATE')")
    public ResponseEntity<ApiResponse<String>> importScore(
            @RequestPart("file") MultipartFile file,
            @PathVariable Long componentId,
            @PathVariable Long semesterId,
            @PathVariable Long subjectId,
            HttpServletRequest httpRequest
    ) {
        gradeService.importScore(file, componentId, semesterId, subjectId);
        String username = TrainingServiceUtil.getUsername(httpRequest);
        historyClient.log(
                username,
                "ADD_SCORE",
                messageUtil.getMessage(MessageConstants.SCORE_ADD_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SCORE_ADD_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.SCORE_ADD_SUCCESS)));
    }
}