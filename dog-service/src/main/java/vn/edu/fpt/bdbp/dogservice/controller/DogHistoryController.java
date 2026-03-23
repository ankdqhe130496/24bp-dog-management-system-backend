package vn.edu.fpt.bdbp.dogservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.DogHistoryResponseDto;
import vn.edu.fpt.bdbp.dogservice.service.DogService;

import java.util.List;

/**
 * API lịch sử thay đổi trạng thái chó.
 */
@RestController
@RequestMapping(CommonConstants.API_PREFIX + "/dogs")
@RequiredArgsConstructor
public class DogHistoryController {

    private final DogService dogService;

    /** Lấy danh sách lịch sử trạng thái của chó theo id (dog id). */
    @GetMapping("/{id}/history")
    public ResponseEntity<ApiResponse<List<DogHistoryResponseDto>>> getDogHistory(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(dogService.getDogHistory(id)));
    }
}
