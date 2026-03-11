package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;
import vn.edu.fpt.bdbp.vetservice.service.MedicalRecordService;

import java.util.List;

/**
 * Medical Record Controller
 * Cung cấp API quản lý hồ sơ bệnh án cho chó nghiệp vụ.
 */
@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/medical-records")
@RequiredArgsConstructor
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    /**
     * Lấy danh sách toàn bộ hồ sơ bệnh án (Dùng cho trang Cases)
     */
    @GetMapping
    @PreAuthorize("hasAuthority('MEDICAL_RECORD_VIEW')")
    public ResponseEntity<ApiResponse<List<MedicalRecord>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.getAll()));
    }

    /**
     * Lấy chi tiết hồ sơ theo ID (Dùng khi click từ danh sách)
     * Trả về thông tin hồ sơ kèm theo danh sách các lần khám (Visits) lồng bên trong.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('MEDICAL_RECORD_VIEW')")
    public ResponseEntity<ApiResponse<MedicalRecord>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.getById(id)));
    }

    /**
     * Tìm kiếm hồ sơ theo mã Code (ví dụ: MR001)
     */
    @GetMapping("/search/{code}")
    @PreAuthorize("hasAuthority('MEDICAL_RECORD_VIEW')")
    public ResponseEntity<ApiResponse<MedicalRecord>> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.getByCode(code)));
    }

    /**
     * Tìm hồ sơ bệnh án dựa trên mã định danh của chó (dogCode)
     */
    @GetMapping("/dog/{dogCode}")
    @PreAuthorize("hasAuthority('MEDICAL_RECORD_VIEW')")
    public ResponseEntity<ApiResponse<MedicalRecord>> getByDogCode(@PathVariable String dogCode) {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.getByDogCode(dogCode)));
    }

    /**
     * Tạo mới hồ sơ bệnh án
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
    public ResponseEntity<ApiResponse<MedicalRecord>> update(
            @PathVariable Integer id,
            @RequestBody MedicalRecord medicalRecord) {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.update(id, medicalRecord)));
    }
}