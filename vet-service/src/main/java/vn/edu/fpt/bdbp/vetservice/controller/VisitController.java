package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
// Lưu ý: Bạn cần import class ResponseCode vào đây (nhấn Alt + Enter trên IDE)
// import vn.edu.fpt.bdbp.common.enums.ResponseCode;
import vn.edu.fpt.bdbp.common.util.ResponseCode;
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
    public ResponseEntity<ApiResponse<List<Visit>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.success(visitService.getAll())
        );
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('VISIT_VIEW')")
    public ResponseEntity<ApiResponse<Visit>> getById(
            @PathVariable Integer id
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(visitService.getById(id))
        );
    }

    @PostMapping
    @PreAuthorize("hasAuthority('VISIT_CREATE')")
    public ResponseEntity<ApiResponse<?>> create(
            @RequestBody Visit visit
    ) {
        try {
            return ResponseEntity.ok(
                    ApiResponse.success(visitService.create(visit))
            );
        } catch (RuntimeException e) {
            // SỬA Ở ĐÂY: Truyền thêm ResponseCode (ví dụ: BAD_REQUEST hoặc ERROR tùy Enum của bạn)
            return ResponseEntity.badRequest().body(ApiResponse.error(ResponseCode.BAD_REQUEST, e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('VISIT_UPDATE')")
    public ResponseEntity<ApiResponse<?>> update(
            @PathVariable Integer id,
            @RequestBody Visit visit
    ) {
        try {
            return ResponseEntity.ok(
                    ApiResponse.success(visitService.update(id, visit))
            );
        } catch (RuntimeException e) {
            // SỬA Ở ĐÂY: Truyền thêm ResponseCode
            return ResponseEntity.badRequest().body(ApiResponse.error(ResponseCode.BAD_REQUEST, e.getMessage()));
        }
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