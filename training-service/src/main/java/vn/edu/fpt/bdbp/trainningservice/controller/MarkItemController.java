package vn.edu.fpt.bdbp.trainningservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.MarkItem;
import vn.edu.fpt.bdbp.trainningservice.service.MarkItemService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/mark-items")
@RequiredArgsConstructor
public class MarkItemController {

    private final MarkItemService markItemService;

    @PostMapping
    @PreAuthorize("hasAuthority('MARK_ITEM_CREATE')")
    public ResponseEntity<ApiResponse<MarkItem>> create(@RequestBody MarkItem markItem) {
        return ResponseEntity.ok(ApiResponse.success(markItemService.create(markItem)));
    }

    @PostMapping("/bulk")
    @PreAuthorize("hasAuthority('MARK_ITEM_CREATE')")
    public ResponseEntity<ApiResponse<List<MarkItem>>> createBulk(@RequestBody List<MarkItem> markItems) {
        return ResponseEntity.ok(ApiResponse.success(markItemService.createBulk(markItems)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('MARK_ITEM_VIEW')")
    public ResponseEntity<ApiResponse<List<MarkItem>>> getAll(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer gradeReportId) {
        return ResponseEntity.ok(ApiResponse.success(markItemService.getAll(keyword, gradeReportId)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('MARK_ITEM_VIEW')")
    public ResponseEntity<ApiResponse<MarkItem>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(markItemService.getById(id)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('MARK_ITEM_UPDATE')")
    public ResponseEntity<ApiResponse<MarkItem>> update(@PathVariable Integer id, @RequestBody MarkItem markItem) {
        return ResponseEntity.ok(ApiResponse.success(markItemService.update(id, markItem)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('MARK_ITEM_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        markItemService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}