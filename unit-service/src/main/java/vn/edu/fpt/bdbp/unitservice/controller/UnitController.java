package vn.edu.fpt.bdbp.unitservice.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.unitservice.entity.Unit;
import vn.edu.fpt.bdbp.unitservice.service.UnitService;

import java.util.List;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 26/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 01/03/2026
 */
@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/units")
@RequiredArgsConstructor
@Slf4j
public class UnitController {

    private final UnitService unitService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Unit>>> getAllUnits() {

        return ResponseEntity.ok(ApiResponse.success(unitService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Unit>> getUnitById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(unitService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Unit>> createUnit(@RequestBody Unit unit) {
        Unit created = unitService.create(unit);
        return ResponseEntity.ok(ApiResponse.success(created));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUnit(@PathVariable Integer id) {
        unitService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
