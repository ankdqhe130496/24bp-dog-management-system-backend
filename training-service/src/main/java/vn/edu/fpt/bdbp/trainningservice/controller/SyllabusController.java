package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusComponentResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusListResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.Syllabus;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusComponent;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.SyllabusService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;
import vn.edu.fpt.bdbp.trainningservice.util.TrainingServiceUtil;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_TRAINING_SYLLABUS)
@RequiredArgsConstructor
public class SyllabusController {

    private final SyllabusService syllabusService;
    private final HistoryLogService userHistoryClient;
    private final MessageUtil messageUtil;

    @PostMapping
    @PreAuthorize("hasAuthority('SYLLABUS_CREATE')")
    public ResponseEntity<ApiResponse<String>> create(
            @RequestBody SyllabusRequest request,
            HttpServletRequest httpRequest
    ) {
        String username = TrainingServiceUtil.getUsername(httpRequest);
        syllabusService.createSyllabus(request, username);
        userHistoryClient.log(
                username,
                "SYLLABUS_CREATE",
                messageUtil.getMessage(MessageConstants.SYLLABUS_CREATE_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SYLLABUS_CREATE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success( messageUtil.getMessage(MessageConstants.SYLLABUS_CREATE_SUCCESS)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('SYLLABUS_VIEW')")
    public ResponseEntity<ApiResponse<Page<SyllabusListResponse>>> getBySubject(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search
    ) {
        Page<Syllabus> list = syllabusService.getAll(search,page, size);
        return ResponseEntity.ok(ApiResponse.success(list.map(Mapper::toSyllabusListResponse)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SYLLABUS_VIEW')")
    public ResponseEntity<ApiResponse<SyllabusResponse>> getDetail(
            @PathVariable Long id
    ) {
        Syllabus syllabus = syllabusService.getById(id);
        return ResponseEntity.ok(ApiResponse.success(Mapper.toSyllabusResponse(syllabus)));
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
        String username = TrainingServiceUtil.getUsername(httpRequest);
        syllabusService.updateSyllabus(id, request, username);
        userHistoryClient.log(
                username,
                "SYLLABUS_UPDATE",
                messageUtil.getMessage(MessageConstants.SYLLABUS_UPDATE_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SYLLABUS_UPDATE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.SYLLABUS_UPDATE_SUCCESS)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SYLLABUS_DELETE') ")
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable Long id,
            HttpServletRequest httpRequest
    ) {
        String username = TrainingServiceUtil.getUsername(httpRequest);
        syllabusService.deleteSyllabus(id);
        userHistoryClient.log(
                username,
                "SYLLABUS_DELETE",
                messageUtil.getMessage(MessageConstants.SYLLABUS_DELETE_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SYLLABUS_DELETE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.SYLLABUS_DELETE_SUCCESS)));
    }

    @PatchMapping("/{id}/activate")
    @PreAuthorize("hasAuthority('SYLLABUS_ACTIVATE') ")
    public ResponseEntity<ApiResponse<String>> activate(
            @PathVariable Long id,
            HttpServletRequest httpRequest
    ) {
        String username = TrainingServiceUtil.getUsername(httpRequest);
        syllabusService.activateSyllabus(id);
        userHistoryClient.log(
                username,
                "SYLLABUS_ACTIVATE",
                messageUtil.getMessage(MessageConstants.SYLLABUS_ACTIVATE_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.SYLLABUS_ACTIVATE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(messageUtil.getMessage(MessageConstants.SYLLABUS_ACTIVATE_SUCCESS)));
    }
}