package vn.edu.fpt.bdbp.authservice.service;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.entity.PermissionEntity;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;

import java.util.List;
import java.util.Set;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 11/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 111/03/2026
 */
@Service
public interface PermissionService {
    Set<PermissionEntity> findByIds(Set<Long> ids);
    List<PermissionEntity> getAllPermissions();
}
