package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.BreedCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedUpdateDto;
import vn.edu.fpt.bdbp.dogservice.service.BreedService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs/breeds")
@RequiredArgsConstructor
public class BreedController {

    private final BreedService breedService;

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponseDto<BreedResponseDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(breedService.getAll(), page, size)));
    }

    @GetMapping("/{breedId}")
    public ResponseEntity<ApiResponse<BreedResponseDto>> getById(@PathVariable("breedId") Long breedId) {
        return ResponseEntity.ok(ApiResponse.success(breedService.getById(breedId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BreedResponseDto>> create(@Valid @RequestBody BreedCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(breedService.create(dto)));
    }

    @PutMapping("/{breedId}")
    public ResponseEntity<ApiResponse<BreedResponseDto>> update(
            @PathVariable("breedId") Long breedId,
            @Valid @RequestBody BreedUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(breedService.update(breedId, dto)));
    }

    @DeleteMapping("/{breedId}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("breedId") Long breedId) {
        breedService.delete(breedId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
