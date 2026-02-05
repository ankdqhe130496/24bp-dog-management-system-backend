    package vn.edu.fpt.bdbp.vetservice.controller;

    import lombok.RequiredArgsConstructor;
    import org.springframework.http.ResponseEntity;
    import org.springframework.security.access.prepost.PreAuthorize;
    import org.springframework.web.bind.annotation.*;
    import vn.edu.fpt.bdbp.common.dto.ApiResponse;
    import vn.edu.fpt.bdbp.vetservice.entity.Drug;
    import vn.edu.fpt.bdbp.vetservice.service.DrugService;

    import java.util.List;

    @RestController
    @RequestMapping("/api/drugs")
    @RequiredArgsConstructor
    public class DrugController {

        private final DrugService service;

        @PostMapping
        @PreAuthorize("hasAuthority('DRUG_CREATE')")
        public ResponseEntity<ApiResponse<Drug>> create(@RequestBody Drug drug) {
            return ResponseEntity.ok(ApiResponse.success(service.create(drug)));
        }

        @GetMapping
        @PreAuthorize("hasAuthority('DRUG_VIEW')")
        public ResponseEntity<ApiResponse<List<Drug>>> getAll() {

            return ResponseEntity.ok(ApiResponse.success(service.getAll()));
        }

        @GetMapping("/{id}")
        @PreAuthorize("hasAuthority('DRUG_VIEW')")
        public Drug getById(@PathVariable Integer id) {
            return service.getById(id);
        }

        @PutMapping("/{id}")
        @PreAuthorize("hasAuthority('DRUG_UPDATE')")
        public Drug update(
                @PathVariable Integer id,
                @RequestBody Drug drug
        ) {
            return service.update(id, drug);
        }

        @DeleteMapping("/{id}")
        @PreAuthorize("hasAuthority('DRUG_DELETE')")
        public void delete(@PathVariable Integer id) {
            service.delete(id);
        }
    }


