package vn.edu.fpt.bdbp.dogservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.service.DogService;

import java.util.List;

@RestController
@RequestMapping("/api/dogs")
public class DogController {
    private final DogService dogService;

    public DogController(DogService dogService) {
        this.dogService = dogService;
    }

    //chuc mung nam moi lvtm
    @GetMapping
    public ResponseEntity<ApiResponse<List<Dog>>> getAllDogs() {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.getAllDog())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Dog>> getDogById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.getByDogId(id))
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Dog>> createDog(
            @Validated @RequestBody DogCreateDto dto
    ) {
        Dog dog = dogService.createDog(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(dog));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Dog>> updateDog(
            @PathVariable Long id,
            @Validated @RequestBody DogUpdateDto dto
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.updateDog(id, dto))
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Dog>> updateDogStatus(
            @PathVariable Long id,
            @RequestParam Long statusId
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(dogService.updateDogStatus(id, statusId))
        );
    }
}
