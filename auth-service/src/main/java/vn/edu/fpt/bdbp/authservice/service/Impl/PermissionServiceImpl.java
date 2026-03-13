package vn.edu.fpt.bdbp.authservice.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.entity.PermissionEntity;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.repository.PermissionRepository;
import vn.edu.fpt.bdbp.authservice.service.PermissionService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 11/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 11/03/2026
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class PermissionServiceImpl implements PermissionService {
    private final PermissionRepository permissionRepository;

    @Override
    public Set<PermissionEntity> findByIds(Set<Long> ids) {

        if (ids == null || ids.isEmpty()) {
            return new HashSet<>();
        }

        return new HashSet<>(permissionRepository.findAllById(ids));
    }

    @Override
    public List<PermissionEntity> getAllPermissions() {
        return permissionRepository.findAll();
    }
}
