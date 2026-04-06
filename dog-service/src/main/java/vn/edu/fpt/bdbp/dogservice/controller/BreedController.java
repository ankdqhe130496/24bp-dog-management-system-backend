package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.BreedCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedUpdateDto;
import vn.edu.fpt.bdbp.dogservice.service.BreedService;

import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/dogs/breeds")
@RequiredArgsConstructor
public class BreedController {

    private final BreedService breedService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<BreedResponseDto>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(breedService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BreedResponseDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(breedService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BreedResponseDto>> create(@Valid @RequestBody BreedCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(breedService.create(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BreedResponseDto>> update(
            @PathVariable Long id,
            @Valid @RequestBody BreedUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(breedService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        breedService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
