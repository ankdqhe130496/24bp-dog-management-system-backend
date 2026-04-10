package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.util.ResponseCode; // Đảm bảo import đúng util này
import vn.edu.fpt.bdbp.vetservice.entity.Visit;
import vn.edu.fpt.bdbp.vetservice.service.VisitService;

import java.util.List;

/**
 * Controller quản lý lịch sử khám bệnh.
 * Trả về trực tiếp Entity Visit để đồng bộ với toàn hệ thống.
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/visits")
@RequiredArgsConstructor
public class VisitController {

    private final VisitService visitService;

    /**
     * Lấy toàn bộ lịch sử khám
     */
    @GetMapping
    @PreAuthorize("hasAuthority('VISIT_VIEW')")
    public ResponseEntity<ApiResponse<List<Visit>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.success(visitService.getAll())
        );
    }

    /**
     * Lấy chi tiết một lượt khám theo ID
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('VISIT_VIEW')")
    public ResponseEntity<ApiResponse<Visit>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(
                ApiResponse.success(visitService.getById(id))
        );
    }

    /**
     * Tạo mới lượt khám và kê đơn
     */
    @PostMapping
    @PreAuthorize("hasAuthority('VISIT_CREATE')")
    public ResponseEntity<ApiResponse<?>> create(@RequestBody Visit visit) {
        try {
            return ResponseEntity.ok(
                    ApiResponse.success(visitService.create(visit))
            );
        } catch (RuntimeException e) {
            // Đã sửa: Sử dụng ResponseCode.BAD_REQUEST cho lỗi logic nghiệp vụ
            return ResponseEntity.badRequest().body(
                    ApiResponse.error(ResponseCode.BAD_REQUEST, e.getMessage())
            );
        }
    }

    /**
     * Cập nhật thông tin lượt khám
     */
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
            // Đã sửa: Trả về ResponseCode rõ ràng
            return ResponseEntity.badRequest().body(
                    ApiResponse.error(ResponseCode.BAD_REQUEST, e.getMessage())
            );
        }
    }

    /**
     * Xóa lượt khám
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('VISIT_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {
        visitService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}