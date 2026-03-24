package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusComponentResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.entity.Syllabus;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusComponent;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.SubjectService;
import vn.edu.fpt.bdbp.trainningservice.service.SyllabusService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_TRAINING_SYLLABUS)
@RequiredArgsConstructor
public class SyllabusController {

    private final SyllabusService syllabusService;
    private final SubjectService subjectService;
    private final HistoryLogService userHistoryClient;

    @PostMapping
    public ResponseEntity<ApiResponse<String>> create(
            @RequestBody SyllabusRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        syllabusService.createSyllabus(request, username);
        userHistoryClient.log(username, "CREATE_SYLLABUS", "Tạo syllabus", true, "SUCCESS");
        return ResponseEntity.ok(ApiResponse.success("Tạo syllabus thành công"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SyllabusResponse>>> getBySubject(
            @RequestParam Long subjectId
    ) {
        List<Syllabus> list = syllabusService.getBySubject(subjectId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        list.stream().map(Mapper::toSyllabusResponse).toList()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SyllabusResponse>> getDetail(
            @PathVariable Long id
    ) {
        Syllabus syllabus = syllabusService.getById(id);

        return ResponseEntity.ok(
                ApiResponse.success(Mapper.toSyllabusResponse(syllabus))
        );
    }

    @GetMapping("/{id}/components")
    public ResponseEntity<ApiResponse<List<SyllabusComponentResponse>>> getComponents(
            @PathVariable Long id
    ) {
        List<SyllabusComponent> syllabusComponents = syllabusService.getBySyllabusId(id);
        return ResponseEntity.ok( ApiResponse.success((syllabusComponents.stream().map(Mapper::toSyllabusComponentResponse).toList())));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> update(
            @PathVariable Long id,
            @RequestBody SyllabusRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);

        Subject subject = subjectService.findById(request.getSubjectId());

        Syllabus syllabus = Mapper.toSyllabusEntity(request, subject);

        syllabusService.updateSyllabus(id, syllabus, username);

        userHistoryClient.log(username, "UPDATE_SYLLABUS", "Cập nhật syllabus", true, "SUCCESS");

        return ResponseEntity.ok(ApiResponse.success("Cập nhật thành công"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable Long id,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);

        syllabusService.deleteSyllabus(id, username);

        userHistoryClient.log(username, "DELETE_SYLLABUS", "Xoá syllabus", true, "SUCCESS");

        return ResponseEntity.ok(ApiResponse.success("Xoá thành công"));
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<ApiResponse<String>> activate(
            @PathVariable Long id,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);

        syllabusService.activateSyllabus(id, username);

        userHistoryClient.log(username, "ACTIVATE_SYLLABUS", "Kích hoạt syllabus", true, "SUCCESS");

        return ResponseEntity.ok(ApiResponse.success("Kích hoạt thành công"));
    }
}