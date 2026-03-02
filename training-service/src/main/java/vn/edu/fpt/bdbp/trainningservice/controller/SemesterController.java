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
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.service.SemesterService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/semesters")
@RequiredArgsConstructor

public class SemesterController {
    private final SemesterService service;

    @GetMapping
    @PreAuthorize("hasAuthority('SEMESTER_VIEW')")
    public ResponseEntity<ApiResponse<List<Semester>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.getAll()));
    }

    @GetMapping("/search")
    @PreAuthorize("hasAuthority('SEMESTER_VIEW')")
    public ResponseEntity<ApiResponse<Page<Semester>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(ApiResponse.success(service.search(keyword, pageable)));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('SEMESTER_CREATE')")
    public ResponseEntity<ApiResponse<Semester>> create(@RequestBody Semester semester) {
        return ResponseEntity.ok(ApiResponse.success(service.create(semester)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('SEMESTER_UPDATE')")
    public ResponseEntity<ApiResponse<Semester>> update(@PathVariable Integer id, @RequestBody Semester semester) {
        return ResponseEntity.ok(ApiResponse.success(service.update(id, semester)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SEMESTER_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
