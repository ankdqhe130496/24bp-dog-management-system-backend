package vn.edu.fpt.bdbp.dogservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;

@RestController
@RequestMapping("/api/couples")
@RequiredArgsConstructor
public class CoupleController {
    private final CoupleRepository coupleRepository;

    //chuc mung nam moi lvtm
    @PostMapping
    public ResponseEntity<Couple> create(@RequestBody Couple couple) {
        Couple saved = coupleRepository.save(couple);
        return ResponseEntity.ok(saved);
    }


    @GetMapping("/{id}")
    public Couple get(@PathVariable Long id) {
        return coupleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Couple not found"));
    }
}
