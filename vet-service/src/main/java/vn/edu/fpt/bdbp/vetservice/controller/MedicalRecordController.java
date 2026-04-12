package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.util.ResponseCode;
import vn.edu.fpt.bdbp.vetservice.dto.MedicalRecordResponse; // Import DTO mới
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;
import vn.edu.fpt.bdbp.vetservice.service.MedicalRecordService;

import java.util.List;

/**
 * Medical Record Controller
 * Đã cập nhật để trả về MedicalRecordResponse (DTO) giúp hiển thị đơn thuốc lồng nhau.
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/medical-records")
@RequiredArgsConstructor
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    /**
     * Lấy danh sách toàn bộ hồ sơ bệnh án
     */
    @GetMapping
    @PreAuthorize("hasAuthority('MEDICAL_RECORD_VIEW')")
    public ResponseEntity<ApiResponse<List<MedicalRecordResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.getAll()));
    }

    /**
     * Lấy chi tiết hồ sơ theo ID
     * Trả về MedicalRecordResponse kèm theo Visits -> Prescriptions -> Drug Name
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('MEDICAL_RECORD_VIEW')")
    public ResponseEntity<ApiResponse<MedicalRecordResponse>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.getById(id)));
    }

    /**
     * Tìm kiếm hồ sơ theo mã Code
     */
    @GetMapping("/search/{code}")
    @PreAuthorize("hasAuthority('MEDICAL_RECORD_VIEW')")
    public ResponseEntity<ApiResponse<MedicalRecordResponse>> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.getByCode(code)));
    }

    /**
     * Tìm hồ sơ bệnh án dựa trên mã chó (dogCode)
     */
    @GetMapping("/dog/{dogCode}")
    @PreAuthorize("hasAuthority('MEDICAL_RECORD_VIEW')")
    public ResponseEntity<ApiResponse<MedicalRecordResponse>> getByDogCode(@PathVariable String dogCode) {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.getByDogCode(dogCode)));
    }

    /**
     * Tạo mới hồ sơ bệnh án
     * Lưu ý: Service.create đang trả về Entity, ta vẫn có thể giữ nguyên
     * hoặc map sang Response nếu FE yêu cầu cấu trúc DTO ngay lập tức.
     */
    @PostMapping
    @PreAuthorize("hasAuthority('MEDICAL_RECORD_CREATE')")
    public ResponseEntity<ApiResponse<MedicalRecord>> create(@RequestBody MedicalRecord medicalRecord) {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.create(medicalRecord)));
    }

    /**
     * Cập nhật thông tin hồ sơ bệnh án
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('MEDICAL_RECORD_UPDATE')")
    public ResponseEntity<ApiResponse<MedicalRecordResponse>> update(
            @PathVariable Integer id,
            @RequestBody MedicalRecord medicalRecord) {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.update(id, medicalRecord)));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAuthority('MEDICAL_RECORD_UPDATE')")
    public ResponseEntity<ApiResponse<?>> updateStatus(
            @PathVariable Integer id,
            @RequestParam String status
    ) {
        try {
            medicalRecordService.updateStatus(id, status);
            return ResponseEntity.ok(ApiResponse.success("Cập nhật trạng thái thành công!"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(ResponseCode.BAD_REQUEST, e.getMessage()));
        }
    }
}