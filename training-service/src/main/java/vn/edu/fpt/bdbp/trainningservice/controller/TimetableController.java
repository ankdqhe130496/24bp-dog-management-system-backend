package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.TimetableEntry;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.TimetableService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;
import vn.edu.fpt.bdbp.trainningservice.util.TrainingServiceUtil;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_TRAINING_TIMETABLE)
@RequiredArgsConstructor
public class TimetableController {

    private final TimetableService timetableService;
    private final MessageUtil messageUtil;
    private final HistoryLogService historyClient;

    @PutMapping("/{entryId}")
    @PreAuthorize("hasAuthority('TIMETABLE_UPDATE') ")
    public ResponseEntity<ApiResponse<TimetableResponse>> update(
            @PathVariable Long entryId,
            @RequestBody TimetableRequest request,
            HttpServletRequest httpRequest
    ) {
        TimetableEntry updated = timetableService.update(entryId, request);
        String username = TrainingServiceUtil.getUsername(httpRequest);
        historyClient.log(
                username,
                "TIMETABLE_UPDATE",
                messageUtil.getMessage(MessageConstants.TIMETABLE_UPDATE_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.TIMETABLE_UPDATE_SUCCESS));
        return ResponseEntity.ok( ApiResponse.success(Mapper.toTimetableResponse(updated)));
    }

    @DeleteMapping("/{entryId}")
    @PreAuthorize("hasAuthority('TIMETABLE_DELETE') ")
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable Long entryId,
            HttpServletRequest httpRequest
    ) {
        timetableService.delete(entryId);
        String username = TrainingServiceUtil.getUsername(httpRequest);
        historyClient.log(
                username,
                "TIMETABLE_DELETE",
                messageUtil.getMessage(MessageConstants.TIMETABLE_DELETE_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.TIMETABLE_DELETE_SUCCESS));
        return ResponseEntity.ok( ApiResponse.success(messageUtil.getMessage(MessageConstants.TIMETABLE_DELETE_SUCCESS)));
    }

    @GetMapping("/semester/{semesterId}")
    public ResponseEntity<ApiResponse<List<TimetableResponse>>> getBySemester(@PathVariable Long semesterId) {
        List<TimetableEntry> entries = timetableService.getBySemester(semesterId);

        List<TimetableResponse> response = entries.stream()
                .map(Mapper::toTimetableResponse)
                .toList();

        return ResponseEntity.ok(ApiResponse.success(response));
    }
}