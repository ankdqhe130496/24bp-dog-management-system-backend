package vn.edu.fpt.bdbp.unitservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.unitservice.entity.UnitHistory;
import vn.edu.fpt.bdbp.unitservice.service.UnitHistoryService;

import java.util.Date;
import java.util.List;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 02/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 02/03/2026
 */
@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/unit-history")
@RequiredArgsConstructor
public class UnitHistoryController {

    private final UnitHistoryService service;

    @GetMapping
    public ResponseEntity<ApiResponse<List<UnitHistory>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.success(service.getAll())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UnitHistory>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(
                ApiResponse.success(service.getById(id))
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UnitHistory>> create(
            @RequestBody UnitHistory request) {

        return ResponseEntity.ok(
                ApiResponse.success(service.create(request))
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UnitHistory>> update(
            @PathVariable Integer id,
            @RequestBody UnitHistory request) {

        return ResponseEntity.ok(
                ApiResponse.success(service.update(id, request))
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.ok(
                ApiResponse.success("Deleted successfully")
        );
    }

    @GetMapping("/by-unit")
    public ResponseEntity<ApiResponse<List<UnitHistory>>> getByUnitCode(
            @RequestParam String unitCode) {

        return ResponseEntity.ok(
                ApiResponse.success(service.getByUnitCode(unitCode))
        );
    }

    @GetMapping("/filter-date")
    public ResponseEntity<ApiResponse<List<UnitHistory>>> filterByDate(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date fromDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date toDate) {

        return ResponseEntity.ok(
                ApiResponse.success(service.filterByDate(fromDate, toDate))
        );
    }
}