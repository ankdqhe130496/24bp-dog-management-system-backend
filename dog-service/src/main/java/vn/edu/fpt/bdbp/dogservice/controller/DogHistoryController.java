package vn.edu.fpt.bdbp.dogservice.controller;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.DogHistoryResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.DogService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogHistoryType;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

/**
 * API lịch sử thay đổi trạng thái chó.
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs")
@RequiredArgsConstructor
public class DogHistoryController {

    private final DogService dogService;

    /** Lấy danh sách lịch sử trạng thái của chó theo dogCode. */
    @GetMapping("/{dogCode}/history")
    @PreAuthorize("hasAuthority('DOG_VIEW')")
    public ResponseEntity<ApiResponse<PagedResponseDto<DogHistoryResponseDto>>> getDogHistory(
            @PathVariable String dogCode,
            @RequestParam(required = false) DogHistoryType historyType,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromTime,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toTime,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(
                        dogService.searchDogHistory(dogCode, historyType, fromTime, toTime, keyword),
                        page, size)));
    }
}
