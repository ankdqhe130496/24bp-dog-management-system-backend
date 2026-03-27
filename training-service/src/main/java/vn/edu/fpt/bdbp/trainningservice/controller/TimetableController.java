package vn.edu.fpt.bdbp.trainningservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.TimetableEntry;
import vn.edu.fpt.bdbp.trainningservice.service.TimetableService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_TRAINING_TIMETABLE)
@RequiredArgsConstructor
public class TimetableController {

    private final TimetableService timetableService;

    @PutMapping("/{entryId}")
    public ResponseEntity<ApiResponse<TimetableResponse>> update(
            @PathVariable Long entryId,
            @RequestBody TimetableRequest request
    ) {
        TimetableEntry updated = timetableService.update(entryId, request);

        return ResponseEntity.ok(
                ApiResponse.success(Mapper.toTimetableResponse(updated))
        );
    }

    @DeleteMapping("/{entryId}")
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable Long entryId
    ) {
        timetableService.delete(entryId);

        return ResponseEntity.ok(
                ApiResponse.success("Deleted successfully")
        );
    }
}