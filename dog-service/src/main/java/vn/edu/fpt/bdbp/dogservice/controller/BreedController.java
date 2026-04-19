package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingReadinessUpdateDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedUpdateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.BreedService;
import vn.edu.fpt.bdbp.dogservice.service.DogService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;

@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs")
@RequiredArgsConstructor
public class BreedController {

    private final BreedService breedService;
    private final DogService dogService;

    @GetMapping("/breeds")
    @PreAuthorize("hasAuthority('BREED_VIEW')")
    public ResponseEntity<ApiResponse<PagedResponseDto<BreedResponseDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(breedService.getAll(), page, size)));
    }

    @GetMapping("/breeds/{breedId}")
    @PreAuthorize("hasAuthority('BREED_VIEW')")
    public ResponseEntity<ApiResponse<BreedResponseDto>> getById(@PathVariable("breedId") Long breedId) {
        return ResponseEntity.ok(ApiResponse.success(breedService.getById(breedId)));
    }

    @PostMapping("/breeds")
    @PreAuthorize("hasAuthority('BREED_CREATE')")
    public ResponseEntity<ApiResponse<BreedResponseDto>> create(@Valid @RequestBody BreedCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(breedService.create(dto)));
    }

    @PutMapping("/breeds/{breedId}")
    @PreAuthorize("hasAuthority('BREED_UPDATE')")
    public ResponseEntity<ApiResponse<BreedResponseDto>> update(
            @PathVariable("breedId") Long breedId,
            @Valid @RequestBody BreedUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(breedService.update(breedId, dto)));
    }

    @DeleteMapping("/breeds/{breedId}")
    @PreAuthorize("hasAuthority('BREED_DELETE')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("breedId") Long breedId) {
        breedService.delete(breedId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /** Cập nhật sẵn sàng phối cho một chó cái chó giống. */
    @PatchMapping("/breeding/{dogCode}/readiness")
    @PreAuthorize("hasAuthority('DOG_UPDATE')")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateBreedingReadiness(
            @PathVariable String dogCode,
            @Validated @RequestBody BreedingReadinessUpdateDto dto) {
        return ResponseEntity.ok(ApiResponse.success(dogService.updateBreedingReadiness(dogCode, dto)));
    }
}
