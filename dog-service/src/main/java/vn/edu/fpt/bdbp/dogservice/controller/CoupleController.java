package vn.edu.fpt.bdbp.dogservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;

@RestController
@RequestMapping("/api/dogs/couples")
@RequiredArgsConstructor
public class CoupleController {
    private final CoupleRepository coupleRepository;

    //chuc mung nam moi lvtm
    @PostMapping
    public ResponseEntity<ApiResponse<Couple>> createCouple(@RequestBody Couple couple) {
        Couple saved = coupleRepository.save(couple);
        return ResponseEntity.ok(ApiResponse.success(saved));
    }


    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Couple>> getCouple(@PathVariable Long id) {
        Couple couple = coupleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Couple not found"));

        return ResponseEntity.ok(ApiResponse.success(couple));
    }
}
