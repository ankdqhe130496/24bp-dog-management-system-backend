package vn.edu.fpt.bdbp.trainningservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.TermSubjectDTO;
import vn.edu.fpt.bdbp.trainningservice.service.TermSubjectService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/term-subjects")
@RequiredArgsConstructor
public class TermSubjectController {
    private final TermSubjectService service;

    @PostMapping
    @PreAuthorize("hasAuthority('TERM_SUBJECT_CREATE')")
    public ResponseEntity<ApiResponse<TermSubjectDTO>> create(@RequestBody TermSubjectDTO dto) {
        return ResponseEntity.ok(ApiResponse.success(service.create(dto)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('TERM_SUBJECT_UPDATE')")
    public ResponseEntity<ApiResponse<TermSubjectDTO>> update(@PathVariable Integer id, @RequestBody TermSubjectDTO dto) {
        return ResponseEntity.ok(ApiResponse.success(service.update(id, dto)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('TERM_SUBJECT_VIEW')")
    public ResponseEntity<ApiResponse<List<TermSubjectDTO>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.getAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('TERM_SUBJECT_VIEW')")
    public ResponseEntity<ApiResponse<TermSubjectDTO>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @GetMapping("/term/{termCode}")
    @PreAuthorize("hasAuthority('TERM_SUBJECT_VIEW')")
    public ResponseEntity<ApiResponse<List<TermSubjectDTO>>> getByTerm(@PathVariable Integer termCode) {
        return ResponseEntity.ok(ApiResponse.success(service.getByTermCode(termCode)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('TERM_SUBJECT_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
