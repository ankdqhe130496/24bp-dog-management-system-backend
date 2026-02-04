package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.service.DrugService;

import java.util.List;

@RestController
@RequestMapping("/api/drugs")
@RequiredArgsConstructor
public class DrugController {

    private final DrugService service;

    // CREATE
    @PostMapping
    public Drug create(@RequestBody Drug drug) {
        return service.create(drug);
    }

    // READ ALL
    @GetMapping
    public List<Drug> getAll() {
        return service.getAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Drug getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    // READ BY CODE
    @GetMapping("/code/{code}")
    public Drug getByCode(@PathVariable String code) {
        return service.getByCode(code);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Drug update(
            @PathVariable Integer id,
            @RequestBody Drug drug
    ) {
        return service.update(id, drug);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
    @GetMapping("/search")
    public List<Drug> search(@RequestParam String keyword) {
        return service.search(keyword);
    }

}
