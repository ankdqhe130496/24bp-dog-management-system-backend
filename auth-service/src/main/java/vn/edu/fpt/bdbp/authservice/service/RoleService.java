package vn.edu.fpt.bdbp.authservice.service;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;


/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
@Service
public interface RoleService {
    RoleEntity findRoleById(Long id);
    boolean isRoleExised(Long id);
}
