package vn.edu.fpt.bdbp.apigateway.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */

@RestController
public class FallbackController {

    @GetMapping("/unit-fallback")
    public ResponseEntity<ApiResponse<String>> unitFallback() {
        return ResponseEntity.ok(ApiResponse.success("Unit service is not available"));
    }

    @GetMapping("/auth-fallback")
    public ResponseEntity<ApiResponse<String>> authFallback() {
        return ResponseEntity.ok(ApiResponse.success("Auth service is not available"));
    }
}