package vn.edu.fpt.bdbp.authservice.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.client.UnitClient;
import vn.edu.fpt.bdbp.authservice.dto.DashboardResponse;
import vn.edu.fpt.bdbp.authservice.dto.UnitDTO;
import vn.edu.fpt.bdbp.authservice.dto.UpdateUserRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserResponse;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;
import vn.edu.fpt.bdbp.authservice.repository.RoleRepository;
import vn.edu.fpt.bdbp.authservice.repository.UserRepository;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.service.UserService;
import vn.edu.fpt.bdbp.authservice.util.UserMapper;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 17/03/2026
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UnitClient unitClient;
    private final UserHistoryService historyLogService;

    @Override
    public Page<UserResponse> getAllUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<UserResponse> result = userRepository.findAll(pageable)
                .map(user -> {
                    UserResponse dto = UserMapper.toDTO(user);

                    if (user.getUnitId() != null) {
                        UnitDTO unit = unitClient.getUnitById(user.getUnitId()).data();
                        dto.setUnit(unit);
                    }
                    return dto;
                });
        return result;
    }

    @Override
    public UserResponse updateUser(Long id, UpdateUserRequest request) {
        UserEntity user = getUserOrThrow(id);
        user.setFullName(request.getFullName());
        user.setPhone(request.getPhone());
        user.setUnitId(request.getUnitId());
        if (request.getRoleId() != null) {
            RoleEntity role = roleRepository.findById(request.getRoleId())
                    .orElseThrow(() -> new RuntimeException("Role không tồn tại"));
            user.setRole(role);
        }
        userRepository.save(user);
        return UserMapper.toDTO(user);
    }

    @Override
    public void changePassword(Long userId, String newPassword) {
        UserEntity user = getUserOrThrow(userId);
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    @Override
    public void assignRole(Long userId, Long roleId) {
        UserEntity user = getUserOrThrow(userId);

        RoleEntity role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role không tồn tại"));

        user.setRole(role);
        userRepository.save(user);
    }

    @Override
    public void updateStatus(Long userId, boolean enabled) {
        UserEntity user = getUserOrThrow(userId);
        user.setEnabled(enabled);
        userRepository.save(user);
    }

    @Override
    public boolean existsById(Long userId) {
        return userRepository.existsById(userId);
    }

    @Override
    public boolean existsByUsername(String targetUsername) {
        return userRepository.existsByUsername(targetUsername);
    }

    @Override
    public void save(UserEntity user) {
        userRepository.save(user);
    }

    @Override
    public DashboardResponse getDashboard() {

        long totalUsers = userRepository.countUsers(null, null);
        long activeUsers = userRepository.countUsers(true, null);
        long inactiveUsers = userRepository.countUsers(false, null);
        long adminUsers = userRepository.countUsers(null, "ADMIN");

        long totalRoles = roleRepository.countRoles(null);

        DashboardResponse response = DashboardResponse.builder()
                .totalUsers(totalUsers)
                .activeUsers(activeUsers)
                .inactiveUsers(inactiveUsers)
                .adminUsers(adminUsers)
                .totalRoles(totalRoles)
                .build();

        return response;
    }

    // ================= PRIVATE =================

    private UserEntity getUserOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));
    }
}
