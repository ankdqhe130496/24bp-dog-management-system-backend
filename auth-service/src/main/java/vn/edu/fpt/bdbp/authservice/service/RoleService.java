package vn.edu.fpt.bdbp.authservice.service;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.dto.RoleRequest;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;

import java.util.List;
import java.util.Optional;
import java.util.Set;


/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
@Service
public interface RoleService {

    RoleEntity createRole(RoleRequest request);
    List<RoleEntity> getAllRoles();
    RoleEntity updateRole(Long id, RoleRequest request);
    void deleteRole(Long id);
    RoleEntity assignPermissions(Long id, Set<Long> permissionIds);
}
