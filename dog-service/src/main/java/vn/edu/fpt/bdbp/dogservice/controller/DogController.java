package vn.edu.fpt.bdbp.dogservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.service.DogService;

import java.util.List;

@RestController
@RequestMapping("/dogs")
public class DogController {
    private final DogService dogService;

    public DogController(DogService dogService) {
        this.dogService = dogService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DogResponseDto>>> getAllDogs() {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.getAllDog())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DogResponseDto>> getDogById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.getByDogId(id))
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DogResponseDto>> createDog(
            @Validated @RequestBody DogCreateDto dto
    ) {
        DogResponseDto dog = dogService.createDog(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(dog));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateDog(
            @PathVariable Long id,
            @Validated @RequestBody DogUpdateDto dto
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.updateDog(id, dto))
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<DogResponseDto>> updateDogStatus(
            @PathVariable Long id,
            @RequestParam Long statusId
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.updateDogStatus(id, statusId))
        );
    }
}
