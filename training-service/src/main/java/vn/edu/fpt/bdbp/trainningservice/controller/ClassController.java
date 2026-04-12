package vn.edu.fpt.bdbp.trainningservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.trainningservice.dto.ClassRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.ClassResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableBatchRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.ClassEntity;
import vn.edu.fpt.bdbp.trainningservice.service.ClassService;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_TRAINING_CLASS )
@RequiredArgsConstructor
public class ClassController {

    private final ClassService classService;

    @PostMapping
    public ResponseEntity<ClassEntity> create(@RequestBody ClassRequest request,
                                        @RequestHeader("username") String username) {
        return ResponseEntity.ok(classService.createClass(request, username));
    }

    @PostMapping("/{classId}/students")
    public ResponseEntity<Void> assignStudents(@PathVariable Long classId,
                                               @RequestBody List<String> dogCodes,
                                               @RequestHeader("username") String username) {
        classService.assignStudents(classId, dogCodes, username);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/transfer")
    public ResponseEntity<Void> transferStudent(@RequestParam String dogCode,
                                                @RequestParam Long fromClassId,
                                                @RequestParam Long toClassId,
                                                @RequestHeader("username") String username) {
        classService.transferStudent(dogCode, fromClassId, toClassId, username);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{classId}/timetable")
    public ResponseEntity<Void> addTimetable(@PathVariable Long classId,
                                             @RequestBody TimetableRequest request,
                                             @RequestHeader("username") String username) {
        classService.addTimetableToClass(classId, request, username);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/semester/{semesterId}/major/{majorId}")
    public ResponseEntity<List<ClassResponse>> getBySemesterAndMajor(@PathVariable Long semesterId,
                                                                     @PathVariable Long majorId) {
        return ResponseEntity.ok(classService.getClassesBySemesterAndMajor(semesterId, majorId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClassResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(classService.getById(id));
    }

    @PostMapping("/timetable/batch")
    public ResponseEntity<Void> addTimetableToMultipleClasses(
            @RequestBody TimetableBatchRequest request,
            @RequestHeader("username") String username) {

        classService.addTimetableToClasses(request.getClassIds(), request.getTimetable(), username);
        return ResponseEntity.ok().build();
    }
}