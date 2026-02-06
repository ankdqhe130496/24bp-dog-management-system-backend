package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;
import vn.edu.fpt.bdbp.vetservice.service.MedicalRecordService;

import java.util.List;
/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/medical-records")
@RequiredArgsConstructor
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    /**
     *
     * @param medicalRecord
     * @return
     */
    @PostMapping
    public ResponseEntity<ApiResponse<MedicalRecord>> create(@RequestBody MedicalRecord medicalRecord) {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.create(medicalRecord)));
    }

    /**
     *
     * @param id
     * @param medicalRecord
     * @return
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<MedicalRecord>> update(
            @PathVariable Integer id,
            @RequestBody MedicalRecord medicalRecord) {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.update(id, medicalRecord)));
    }

    /**
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MedicalRecord>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.getById(id)));
    }

    /**
     *
     * @param code
     * @return
     */

    @GetMapping("/code/{code}")
    public ResponseEntity<ApiResponse<MedicalRecord>> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.getByCode(code)));
    }

    /**
     *
     * @return
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<MedicalRecord>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(medicalRecordService.getAll()));
    }

}
