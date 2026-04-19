package vn.edu.fpt.bdbp.dogservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleChildrenPagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleDogsResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleStatusUpdateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.CoupleService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;

import java.util.List;

/**
 * API quản lý cặp đôi (ghép đôi) và danh sách chó con theo cặp.
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs/couples")
@RequiredArgsConstructor
public class CoupleController {
    private final CoupleService coupleService;

    /** Tạo cặp đôi mới (bố, mẹ, ngày phối). */
    @PostMapping
    @PreAuthorize("hasAuthority('COUPLE_CREATE')")
    public ResponseEntity<ApiResponse<CoupleResponseDto>> createCouple(
            @Valid @RequestBody CoupleCreateDto dto) {
        CoupleResponseDto created = coupleService.createCouple(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(created));
    }

    /** Lấy chi tiết một cặp đôi theo id. */
    @GetMapping("/{coupleId}")
    @PreAuthorize("hasAuthority('COUPLE_VIEW')")
    public ResponseEntity<ApiResponse<CoupleResponseDto>> getCouple(@PathVariable Long coupleId) {
        CoupleResponseDto couple = coupleService.getByCoupleId(coupleId);
        return ResponseEntity.ok(ApiResponse.success(couple));
    }

    /** Lấy danh sách tất cả cặp đôi. */
    @GetMapping
    @PreAuthorize("hasAuthority('COUPLE_VIEW')")
    public ResponseEntity<ApiResponse<PagedResponseDto<CoupleResponseDto>>> getAllCouples(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(coupleService.getAllCouples(), page, size)));
    }

    /** Danh sách chó con thuộc cặp đôi (id là coupleId).  */
    @GetMapping("/{coupleId}/children")
    @PreAuthorize("hasAuthority('COUPLE_VIEW')")
    public ResponseEntity<ApiResponse<CoupleChildrenPagedResponseDto>> getDogsByCoupleId(
            @PathVariable Long coupleId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        CoupleDogsResponseDto result = coupleService.getDogsByCoupleId(coupleId);
        CoupleChildrenPagedResponseDto response = new CoupleChildrenPagedResponseDto(
                result.getCouple(),
                PaginationUtil.paginate(result.getDogs(), page, size)
        );
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Danh sách chó đực để chọn phối (dropdown, không phân trang): còn sống, workflow "Chó giống".
     * Lọc giống (optional): {@code maleBreedId}; alias {@code breedId}.
     * Tìm nhanh (optional): {@code keyword} — khớp một phần mã chó hoặc tên.
     */
    @GetMapping("/males")
    @PreAuthorize("hasAuthority('COUPLE_VIEW')")
    public ResponseEntity<ApiResponse<List<DogResponseDto>>> getBreedingMaleCandidates(
            @RequestParam(required = false) Long maleBreedId,
            @RequestParam(name = "breedId", required = false) Long breedIdLegacy,
            @RequestParam(required = false) String keyword) {
        Long breedFilter = maleBreedId != null ? maleBreedId : breedIdLegacy;
        return ResponseEntity.ok(ApiResponse.success(
                coupleService.getBreedingMaleDogs(breedFilter, keyword)));
    }

    /**
     * Danh sách chó cái để chọn phối (dropdown, không phân trang): còn sống, sẵn sàng phối, workflow "Chó giống".
     * Lọc giống (optional): {@code femaleBreedId}; alias {@code breedId}.
     * Tìm nhanh (optional): {@code keyword} — khớp một phần mã chó hoặc tên.
     */
    @GetMapping("/females-ready")
    @PreAuthorize("hasAuthority('COUPLE_VIEW')")
    public ResponseEntity<ApiResponse<List<DogResponseDto>>> getBreedingFemaleReadyCandidates(
            @RequestParam(required = false) Long femaleBreedId,
            @RequestParam(name = "breedId", required = false) Long breedIdLegacy,
            @RequestParam(required = false) String keyword) {
        Long breedFilter = femaleBreedId != null ? femaleBreedId : breedIdLegacy;
        return ResponseEntity.ok(ApiResponse.success(
                coupleService.getBreedingFemaleReadyDogs(breedFilter, keyword)));
    }

    /** Cập nhật trạng thái cặp đôi theo workflow. */
    @PatchMapping("/{coupleId}/status")
    @PreAuthorize("hasAuthority('COUPLE_UPDATE')")
    public ResponseEntity<ApiResponse<CoupleResponseDto>> updateCoupleStatus(
            @PathVariable Long coupleId,
            @Valid @RequestBody CoupleStatusUpdateDto dto) {
        CoupleResponseDto updated = coupleService.updateCoupleStatus(coupleId, dto.getStatus());
        return ResponseEntity.ok(ApiResponse.success(updated));
    }

}
