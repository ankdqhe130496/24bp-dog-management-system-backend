package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusComponentResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusListResponse;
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
    private final HistoryLogService userHistoryClient;

    @PostMapping
    @PreAuthorize("hasAuthority('SYLLABUS_CREATE')")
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
    @PreAuthorize("hasAuthority('SYLLABUS_VIEW')")
    public ResponseEntity<ApiResponse<Page<SyllabusListResponse>>> getBySubject(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<Syllabus> list = syllabusService.getAll(page, size);

        return ResponseEntity.ok(ApiResponse.success(list.map(Mapper::toSyllabusListResponse)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SYLLABUS_VIEW')")
    public ResponseEntity<ApiResponse<SyllabusResponse>> getDetail(
            @PathVariable Long id
    ) {
        Syllabus syllabus = syllabusService.getById(id);

        return ResponseEntity.ok(
                ApiResponse.success(Mapper.toSyllabusResponse(syllabus))
        );
    }

    @GetMapping("/{id}/components")
    @PreAuthorize("hasAuthority('SYLLABUS_VIEW') AND hasAuthority('SCORE_COMPONENT_VIEW')")
    public ResponseEntity<ApiResponse<List<SyllabusComponentResponse>>> getComponents(
            @PathVariable Long id
    ) {
        List<SyllabusComponent> syllabusComponents = syllabusService.getBySyllabusId(id);
        return ResponseEntity.ok( ApiResponse.success((syllabusComponents.stream().map(Mapper::mapComponentTree).toList())));
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('SYLLABUS_UPDATE') ")
    public ResponseEntity<ApiResponse<String>> update(
            @PathVariable Long id,
            @RequestBody SyllabusRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = httpRequest.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);
        syllabusService.updateSyllabus(id, request, username);

        userHistoryClient.log(username, "UPDATE_SYLLABUS", "Cập nhật syllabus", true, "SUCCESS");

        return ResponseEntity.ok(ApiResponse.success("Cập nhật thành công"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SYLLABUS_DELETE') ")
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
    @PreAuthorize("hasAuthority('SYLLABUS_ACTIVATE') ")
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