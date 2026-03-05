package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.vetservice.dto.VisitResponse;
import vn.edu.fpt.bdbp.vetservice.entity.Visit;
import vn.edu.fpt.bdbp.vetservice.service.VisitService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/visits")
@RequiredArgsConstructor
public class VisitController {

    private final VisitService visitService;

    @GetMapping
    @PreAuthorize("hasAuthority('VISIT_VIEW')")
    public ResponseEntity<ApiResponse<List<VisitResponse>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.success(visitService.getAll())
        );
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('VISIT_VIEW')")
    public ResponseEntity<ApiResponse<VisitResponse>> getById(
            @PathVariable Integer id
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(visitService.getById(id))
        );
    }

    @PostMapping
    @PreAuthorize("hasAuthority('VISIT_CREATE')")
    public ResponseEntity<ApiResponse<VisitResponse>> create(
            @RequestBody Visit visit
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(visitService.create(visit))
        );
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('VISIT_UPDATE')")
    public ResponseEntity<ApiResponse<VisitResponse>> update(
            @PathVariable Integer id,
            @RequestBody Visit visit
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(visitService.update(id, visit))
        );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('VISIT_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable Integer id
    ) {
        visitService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

}