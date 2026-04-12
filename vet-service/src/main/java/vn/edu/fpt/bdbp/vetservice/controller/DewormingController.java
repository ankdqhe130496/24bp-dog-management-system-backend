package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.vetservice.entity.Deworming;
import vn.edu.fpt.bdbp.vetservice.service.DewormingService;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dewormings")
@RequiredArgsConstructor
public class DewormingController {

    private final DewormingService dewormingService;

    @PostMapping
    @PreAuthorize("hasAuthority('DEWORMING_CREATE')")
    public ResponseEntity<ApiResponse<Deworming>> create(@RequestBody Deworming deworming) {
        return ResponseEntity.ok(ApiResponse.success(dewormingService.create(deworming)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('DEWORMING_VIEW')")
    public ResponseEntity<ApiResponse<List<Deworming>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(dewormingService.getAll()));
    }

    @GetMapping("/dog/{dogCode}")
    @PreAuthorize("hasAuthority('DEWORMING_VIEW')")
    public ResponseEntity<ApiResponse<List<Deworming>>> getByDogCode(@PathVariable String dogCode) {
        return ResponseEntity.ok(ApiResponse.success(dewormingService.getByDogCode(dogCode)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('DEWORMING_VIEW')")
    public ResponseEntity<ApiResponse<Deworming>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(dewormingService.getById(id)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('DEWORMING_UPDATE')")
    public ResponseEntity<ApiResponse<Deworming>> update(@PathVariable Integer id, @RequestBody Deworming deworming) {
        return ResponseEntity.ok(ApiResponse.success(dewormingService.update(id, deworming)));
    }
}