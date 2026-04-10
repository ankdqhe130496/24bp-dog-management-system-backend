package vn.edu.fpt.bdbp.dogservice.controller;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.DogHistoryResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.DogService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;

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
    public ResponseEntity<ApiResponse<PagedResponseDto<DogHistoryResponseDto>>> getDogHistory(
            @PathVariable String dogCode,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                PaginationUtil.paginate(dogService.getDogHistory(dogCode), page, size)));
    }
}
