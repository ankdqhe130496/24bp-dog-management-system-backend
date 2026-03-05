package vn.edu.fpt.bdbp.trainningservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.service.SubjectService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectService subjectService;

    @PostMapping
    @PreAuthorize("hasAuthority('SUBJECT_CREATE')")
    public ResponseEntity<ApiResponse<Subject>> create(@RequestBody Subject subject) {
        return ResponseEntity.ok(ApiResponse.success(subjectService.create(subject)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('SUBJECT_VIEW')")
    public ResponseEntity<ApiResponse<List<Subject>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(subjectService.getAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SUBJECT_VIEW')")
    public ResponseEntity<ApiResponse<Subject>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(subjectService.getById(id)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('SUBJECT_UPDATE')")
    public ResponseEntity<ApiResponse<Subject>> update(
            @PathVariable Integer id,
            @RequestBody Subject subject
    ) {
        return ResponseEntity.ok(ApiResponse.success(subjectService.update(id, subject)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SUBJECT_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        subjectService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
    @GetMapping("/search")
    @PreAuthorize("hasAuthority('SUBJECT_VIEW')")
    public ResponseEntity<ApiResponse<Page<Subject>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(ApiResponse.success(subjectService.search(keyword, pageable)));
    }
}