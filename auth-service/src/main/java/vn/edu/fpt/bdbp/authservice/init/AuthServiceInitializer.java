package vn.edu.fpt.bdbp.authservice.init;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.authservice.dto.PermissionResponse;
import vn.edu.fpt.bdbp.authservice.entity.PermissionEntity;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;
import vn.edu.fpt.bdbp.authservice.repository.PermissionRepository;
import vn.edu.fpt.bdbp.authservice.repository.RoleRepository;
import vn.edu.fpt.bdbp.authservice.repository.UserRepository;
import vn.edu.fpt.bdbp.authservice.util.PermissionConstants;

import java.util.HashSet;
import java.util.Set;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
@Component
@RequiredArgsConstructor
@Transactional
public class AuthServiceInitializer implements CommandLineRunner {

    private final PermissionRepository permissionRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * @param args
     */
    @Override
    public void run(String... args) {

        // 1. Init permissions
        Set<PermissionEntity> adminPermissions = new HashSet<>();
        for (PermissionResponse permissionDTO : PermissionConstants.ADMIN_PERMISSIONS) {
            PermissionEntity permissionEntity = new PermissionEntity();
            permissionEntity.setName(permissionDTO.getName());
            permissionEntity.setCategory(permissionDTO.getCategory());
            permissionEntity.setAction(permissionDTO.getAction());
            permissionEntity.setDescription(permissionDTO.getDescription());
            PermissionEntity p = permissionRepository
                    .findByName(permissionDTO.getName())
                    .orElseGet(() -> permissionRepository.save(permissionEntity)
                    );
            adminPermissions.add(p);
        }

        // 2. Init admin role
        RoleEntity adminRole = roleRepository.findByName("ADMIN")
                .orElseGet(() -> {
                    RoleEntity role = new RoleEntity();
                    role.setName("ADMIN");
                    role.setPermissions(adminPermissions);
                    return roleRepository.save(role);
                });

        // Nếu role đã tồn tại nhưng thiếu permission
        if (!adminRole.getPermissions().containsAll(adminPermissions)) {
            adminRole.getPermissions().addAll(adminPermissions);
            roleRepository.save(adminRole);
        }

        // 3. Init admin account (chỉ khi chưa tồn tại)
        if (!userRepository.existsByUsername("admin")) {
            UserEntity admin = new UserEntity();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin@123"));
            admin.setRole(adminRole);
            userRepository.save(admin);
        }
    }
}
