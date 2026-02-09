    package vn.edu.fpt.bdbp.vetservice.controller;

    import lombok.RequiredArgsConstructor;
    import org.springframework.http.ResponseEntity;
    import org.springframework.security.access.prepost.PreAuthorize;
    import org.springframework.web.bind.annotation.*;
    import vn.edu.fpt.bdbp.common.constants.CommonConstants;
    import vn.edu.fpt.bdbp.common.dto.ApiResponse;
    import vn.edu.fpt.bdbp.vetservice.entity.Drug;
    import vn.edu.fpt.bdbp.vetservice.service.DrugService;

    import java.util.List;
    /**
     * CREATE BY:
     * CREATE DATE:
     * UPDATE BY:
     * UPDATE DATE:
     */
    @RestController
    @RequestMapping(CommonConstants.API_PREFIX + "/drugs")
    @RequiredArgsConstructor
    public class DrugController {

        private final DrugService drugService;

        /**
         *
         * @param drug
         * @return
         */
        @PostMapping
        @PreAuthorize("hasAuthority('DRUG_CREATE')")
        public ResponseEntity<ApiResponse<Drug>> create(@RequestBody Drug drug) {
            return ResponseEntity.ok(ApiResponse.success(drugService.create(drug)));
        }

        /**
         *
         * @return
         */
        @GetMapping
        @PreAuthorize("hasAuthority('DRUG_VIEW')")
        public ResponseEntity<ApiResponse<List<Drug>>> getAll() {
            return ResponseEntity.ok(ApiResponse.success(drugService.getAll()));
        }

        /**
         *
         * @param id
         * @return
         */
        @GetMapping("/{id}")
        @PreAuthorize("hasAuthority('DRUG_VIEW')")
        public ResponseEntity<ApiResponse<Drug>> getById(@PathVariable Integer id) {
            return ResponseEntity.ok(ApiResponse.success(drugService.getById(id)));
        }

        /**
         *
         * @param id
         * @param drug
         * @return
         */
        @PutMapping("/{id}")
        @PreAuthorize("hasAuthority('DRUG_UPDATE')")
        public ResponseEntity<ApiResponse<Drug>> update(
                @PathVariable Integer id,
                @RequestBody Drug drug
        ) {
            return ResponseEntity.ok(ApiResponse.success(drugService.update(id, drug)));
        }

    }


