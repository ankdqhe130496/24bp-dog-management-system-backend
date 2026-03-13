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
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import vn.edu.fpt.bdbp.trainningservice.service.MajorService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/majors")
@RequiredArgsConstructor
public class MajorController {

    private final MajorService majorService;

    @PostMapping
    @PreAuthorize("hasAuthority('MAJOR_CREATE')")
    public ResponseEntity<ApiResponse<Major>> create(@RequestBody Major major) {
        return ResponseEntity.ok(ApiResponse.success(majorService.create(major)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('MAJOR_VIEW')")
    public ResponseEntity<ApiResponse<List<Major>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(majorService.getAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('MAJOR_VIEW')")
    public ResponseEntity<ApiResponse<Major>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(majorService.getById(id)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('MAJOR_UPDATE')")
    public ResponseEntity<ApiResponse<Major>> update(@PathVariable Integer id, @RequestBody Major major) {
        return ResponseEntity.ok(ApiResponse.success(majorService.update(id, major)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('MAJOR_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        majorService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @GetMapping("/search")
    @PreAuthorize("hasAuthority('MAJOR_VIEW')")
    public ResponseEntity<ApiResponse<Page<Major>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(ApiResponse.success(majorService.search(keyword, pageable)));
    }
}