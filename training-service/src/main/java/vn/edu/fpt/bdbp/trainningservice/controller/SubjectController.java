package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.annotation.Nonnull;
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
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusSubjectResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.entity.Syllabus;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.SubjectService;
import vn.edu.fpt.bdbp.trainningservice.service.SyllabusService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_TRAINING_SUBJECT)
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectService subjectService;
    private final HistoryLogService historyClient;
    private final SyllabusService syllabusService;

    @PostMapping
    @PreAuthorize("hasAuthority('SUBJECT_CREATE')")
    public ResponseEntity<ApiResponse<SubjectResponse>> create(@RequestBody SubjectRequest request,
                                                               @Nonnull HttpServletRequest http) {

        String username = http.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        Subject s = subjectService.create(request);
        historyClient.log(username, "CREATE_SUBJECT", "Tạo môn học", true, "SUCCESS");
        return ResponseEntity.ok(ApiResponse.success(Mapper.toSubjectResponse(s)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('SUBJECT_VIEW')")
    public ResponseEntity<ApiResponse<Page<SubjectResponse>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(ApiResponse.success(subjectService.getAll(page, size).map(Mapper::toSubjectResponse)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('SUBJECT_UPDATE')")
    public ResponseEntity<ApiResponse<SubjectResponse>> update(@PathVariable Long id,
                                                 @RequestBody SubjectRequest request,
                                                 HttpServletRequest http) {
        String username = http.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        Subject s = subjectService.update(id, request);
        historyClient.log(username, "UPDATE_SUBJECT", "Cập nhật môn học", true, "SUCCESS");
        return ResponseEntity.ok(ApiResponse.success(Mapper.toSubjectResponse(s)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SUBJECT_DELETE')")
    public ResponseEntity<ApiResponse<?>> delete(@PathVariable Long id,
                                                 HttpServletRequest http) {
        String username = http.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        subjectService.delete(id);
        historyClient.log(username, "DELETE_SUBJECT", "Xóa môn học", true, "SUCCESS");
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    @GetMapping("/{id}/syllabuses")
    @PreAuthorize("hasAuthority('SUBJECT_VIEW') AND hasAuthority('SYLLABUS_VIEW')")
    public ResponseEntity<ApiResponse<List<SyllabusSubjectResponse>>> getSyllabuses(@PathVariable Long id,
                                                                                    HttpServletRequest http) {
        List<Syllabus> syllabusList = syllabusService.getBySubjectId(id);
        return ResponseEntity.ok(ApiResponse.success(syllabusList.stream().map(Mapper::toSyllabusSubjectResponse).toList()));
    }
}