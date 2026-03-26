package vn.edu.fpt.bdbp.trainningservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableResponse;
import vn.edu.fpt.bdbp.trainningservice.service.TimetableService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(CommonConstants.API_TRAINING_TIMETABLE)
@RequiredArgsConstructor
public class TimetableController {

    private final TimetableService timetableService;

    @PostMapping("/generate")
    public ResponseEntity<List<TimetableResponse>> generate(
            @RequestBody TimetableRequest request
    ) {
        return ResponseEntity.ok(
                timetableService.generateDay(
                        request.getSemesterId(),
                        request.getSeasonId(),
                        request.getDate()
                ).stream().map(Mapper::toResponse).toList()
        );
    }

    @GetMapping
    public ResponseEntity<List<TimetableResponse>> get(
            @RequestParam Long semesterId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return ResponseEntity.ok(
                timetableService.getByDate(semesterId, date)
                        .stream().map(Mapper::toResponse).toList()
        );
    }
}