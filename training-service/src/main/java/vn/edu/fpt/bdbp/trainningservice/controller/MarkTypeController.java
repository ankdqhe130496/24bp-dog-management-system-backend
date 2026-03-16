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
import vn.edu.fpt.bdbp.trainningservice.entity.MarkType;
import vn.edu.fpt.bdbp.trainningservice.service.MarkTypeService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/mark-types")
@RequiredArgsConstructor

public class MarkTypeController {
    private final MarkTypeService service;

    @GetMapping
    @PreAuthorize("hasAuthority('MARK_TYPE_VIEW')")
    public ResponseEntity<ApiResponse<List<MarkType>>> getAll(@RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(ApiResponse.success(service.getAll(keyword)));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('MARK_TYPE_CREATE')")
    public ResponseEntity<ApiResponse<MarkType>> create(@RequestBody MarkType markType) {
        return ResponseEntity.ok(ApiResponse.success(service.create(markType)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('MARK_TYPE_VIEW')")
    public ResponseEntity<ApiResponse<MarkType>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('MARK_TYPE_UPDATE')")
    public ResponseEntity<ApiResponse<MarkType>> update(@PathVariable Integer id, @RequestBody MarkType markType) {
        return ResponseEntity.ok(ApiResponse.success(service.update(id, markType)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('MARK_TYPE_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
