package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.vetservice.entity.DiseaseDictionary;
import vn.edu.fpt.bdbp.vetservice.service.DiseaseDictionaryService;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/disease-dictionary")
@RequiredArgsConstructor
public class DiseaseDictionaryController {

    private final DiseaseDictionaryService diseaseService;

    @PostMapping
    @PreAuthorize("hasAuthority('DISEASE_DICTIONARY_CREATE')")
    public ResponseEntity<ApiResponse<DiseaseDictionary>> create(@RequestBody DiseaseDictionary disease) {
        return ResponseEntity.ok(ApiResponse.success(diseaseService.create(disease)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('DISEASE_DICTIONARY_VIEW')")
    public ResponseEntity<ApiResponse<List<DiseaseDictionary>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(diseaseService.getAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('DISEASE_DICTIONARY_VIEW')")
    public ResponseEntity<ApiResponse<DiseaseDictionary>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.success(diseaseService.getById(id)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('DISEASE_DICTIONARY_UPDATE')")
    public ResponseEntity<ApiResponse<DiseaseDictionary>> update(
            @PathVariable Integer id,
            @RequestBody DiseaseDictionary disease
    ) {
        return ResponseEntity.ok(ApiResponse.success(diseaseService.update(id, disease)));
    }
}