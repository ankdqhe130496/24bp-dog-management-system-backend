package vn.edu.fpt.bdbp.trainningservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.TermSubjectDTO;
import vn.edu.fpt.bdbp.trainningservice.entity.TermSubject;
import vn.edu.fpt.bdbp.trainningservice.service.TermSubjectService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/term-subjects")
@RequiredArgsConstructor
public class TermSubjectController {
    private final TermSubjectService service;

    @PostMapping
    @PreAuthorize("hasAuthority('TERM_SUBJECT_CREATE')")
    public ResponseEntity<ApiResponse<TermSubject>> create(@RequestBody TermSubject termSubject) {
        return ResponseEntity.ok(ApiResponse.success(service.create(termSubject)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('TERM_SUBJECT_UPDATE')")
    public ResponseEntity<ApiResponse<TermSubject>> update(@PathVariable Integer id, @RequestBody TermSubject termSubject) {
        return ResponseEntity.ok(ApiResponse.success(service.update(id, termSubject)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('TERM_SUBJECT_VIEW')")
    public ResponseEntity<ApiResponse<List<TermSubject>>> getAll(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer termCode) {
        return ResponseEntity.ok(ApiResponse.success(service.getAll(keyword, termCode)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('TERM_SUBJECT_VIEW')")
    public ResponseEntity<ApiResponse<TermSubject>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('TERM_SUBJECT_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
