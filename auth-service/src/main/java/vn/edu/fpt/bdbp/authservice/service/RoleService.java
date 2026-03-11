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

    boolean isRoleExised(Long id);

    RoleEntity createRole(RoleRequest request);

    RoleEntity updateRole(Long id, RoleRequest request);

    Optional<RoleEntity> findById(Long id);

    List<RoleEntity> getAllRoles();

    RoleEntity save(RoleEntity role);

    void deleteRole(Long id);

}
