package vn.edu.fpt.bdbp.authservice.service;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.dto.RoleRequest;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;

import java.util.List;
import java.util.Set;

@Service
public interface RoleService {

    RoleEntity createRole(RoleRequest request);
    List<RoleEntity> getAllRoles();
    RoleEntity updateRole(Long id, RoleRequest request);
    void deleteRole(Long id);
    RoleEntity assignPermissions(Long id, Set<Long> permissionIds);

    RoleEntity getById(Long id);
}
