package vn.edu.fpt.bdbp.authservice.service;

import vn.edu.fpt.bdbp.authservice.dto.RegisterRequest;
/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
public interface AuthService {
    void register(RegisterRequest request);
    void logout(String token);
}
