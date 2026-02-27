package vn.edu.fpt.bdbp.dogservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;

@RestController
@RequestMapping("/api/couples")
@RequiredArgsConstructor
public class CoupleController {
    private final CoupleRepository coupleRepository;

    @PostMapping
    public Couple create(@RequestBody Couple couple) {
        return coupleRepository.save(couple);
    }


    @GetMapping("/{id}")
    public Couple get(@PathVariable Long id) {
        return coupleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Couple not found"));
    }
}
