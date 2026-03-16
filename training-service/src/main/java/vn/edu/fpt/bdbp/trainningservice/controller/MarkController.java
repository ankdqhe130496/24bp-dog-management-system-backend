package vn.edu.fpt.bdbp.trainningservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.Mark;
import vn.edu.fpt.bdbp.trainningservice.service.MarkService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/marks")
@RequiredArgsConstructor
public class MarkController {

    private final MarkService markService;

    @PostMapping
    @PreAuthorize("hasAuthority('MARK_CREATE')")
    public ResponseEntity<ApiResponse<Mark>> create(@RequestBody Mark mark) {
        return ResponseEntity.ok(ApiResponse.success(markService.create(mark)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('MARK_VIEW')")
    public ResponseEntity<ApiResponse<List<Mark>>> getAll(@RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(ApiResponse.success(markService.getAll(keyword)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('MARK_VIEW')")
    public ResponseEntity<ApiResponse<Mark>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(markService.getById(id)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('MARK_UPDATE')")
    public ResponseEntity<ApiResponse<Mark>> update(@PathVariable Integer id, @RequestBody Mark mark) {
        return ResponseEntity.ok(ApiResponse.success(markService.update(id, mark)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('MARK_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        markService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}