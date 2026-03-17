package vn.edu.fpt.bdbp.authservice.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.dto.RoleRequest;
import vn.edu.fpt.bdbp.authservice.entity.PermissionEntity;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.repository.PermissionRepository;
import vn.edu.fpt.bdbp.authservice.repository.RoleRepository;
import vn.edu.fpt.bdbp.authservice.service.RoleService;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;

import java.util.HashSet;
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
@RequiredArgsConstructor
@Slf4j
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    @Override
    public RoleEntity createRole(RoleRequest request) {
        RoleEntity role = new RoleEntity();
        role.setName(request.getName());
        if (request.getPermissionIds() != null && !request.getPermissionIds().isEmpty()) {
            Set<PermissionEntity> permissions =
                    new HashSet<>(permissionRepository.findAllById(request.getPermissionIds()));
            role.setPermissions(permissions);
        }
        roleRepository.save(role);
        return role;
    }

    @Override
    public List<RoleEntity> getAllRoles() {
        List<RoleEntity> roles = roleRepository.findAll();

        return roles;
    }

    @Override
    public RoleEntity updateRole(Long id, RoleRequest request) {

        RoleEntity role = getRoleOrThrow(id);
        role.setName(request.getName());
        if (request.getPermissionIds() != null) {
            Set<PermissionEntity> permissions =
                    new HashSet<>(permissionRepository.findAllById(request.getPermissionIds()));
            role.setPermissions(permissions);
        }
        roleRepository.save(role);

        return role;
    }

    @Override
    public void deleteRole(Long id) {
        RoleEntity role = getRoleOrThrow(id);
        roleRepository.delete(role);

    }

    @Override
    public RoleEntity assignPermissions(Long id, Set<Long> permissionIds) {
        RoleEntity role = getRoleOrThrow(id);
        Set<PermissionEntity> permissions =
                new HashSet<>(permissionRepository.findAllById(permissionIds));
        role.setPermissions(permissions);
        roleRepository.save(role);

        return role;
    }

    private RoleEntity getRoleOrThrow(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(MessageConstants.ROLE_NOT_EXISTED));
    }
}
