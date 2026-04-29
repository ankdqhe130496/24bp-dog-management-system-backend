package vn.edu.fpt.bdbp.authservice.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.dto.RoleRequest;
import vn.edu.fpt.bdbp.authservice.entity.PermissionEntity;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.repository.PermissionRepository;
import vn.edu.fpt.bdbp.authservice.repository.RoleRepository;
import vn.edu.fpt.bdbp.authservice.service.RoleService;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final MessageUtil messageUtil;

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
        return roleRepository.findAll();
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
                .orElseThrow(() -> new RuntimeException(messageUtil.getMessage(MessageConstants.ROLE_NOT_EXISTED)));
    }
    @Override
    public RoleEntity getById(Long id){
        return getRoleOrThrow(id);

    }

}
