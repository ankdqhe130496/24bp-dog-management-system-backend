package vn.edu.fpt.bdbp.authservice.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.client.UnitClient;
import vn.edu.fpt.bdbp.authservice.dto.DashboardResponse;
import vn.edu.fpt.bdbp.authservice.dto.UnitDTO;
import vn.edu.fpt.bdbp.authservice.dto.UpdateUserRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserDTO;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;
import vn.edu.fpt.bdbp.authservice.repository.RoleRepository;
import vn.edu.fpt.bdbp.authservice.repository.UserRepository;
import vn.edu.fpt.bdbp.authservice.service.UserService;
import vn.edu.fpt.bdbp.authservice.util.UserMapper;

import java.util.ArrayList;
import java.util.List;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UnitClient unitClient;
    /**
     *
     * @return
     */
    @Override
    public Page<UserDTO> getAllUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<UserEntity> userEntities = userRepository.findAll(pageable);
        return userEntities.map(user -> {
            UserDTO userDTO = UserMapper.toDTO(user);
            if (user.getUnitId() != null) {
                UnitDTO unit = unitClient
                        .getUnitById(user.getUnitId())
                        .data();
                userDTO.setUnit(unit);
            }
            return userDTO;
        });
    }



    /**
     *
     * @param id
     * @param dto
     * @return
     */
    @Override
    public UserDTO updateUser(Long id, UpdateUserRequest dto) {
        UserEntity user = getUserOrThrow(id);

        user.setFullName(dto.getFullName());
        user.setPhone(dto.getPhone());
        user.setUnitId(dto.getUnitId());
        RoleEntity role = roleRepository.findById(dto.getRoleId()).orElse(null);
        user.setRole(role);
        UserEntity saved = userRepository.save(user);
        return UserMapper.toDTO(saved);
    }

    /**
     *
     * @param userId
     * @param newPassword
     */
    @Override
    public void changePassword(Long userId, String newPassword) {
        UserEntity user = getUserOrThrow(userId);
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    /**
     *
     * @param oldPassword
     * @param newPassword
     */
    @Override
    public void changeMyPassword(String oldPassword, String newPassword) {
        UserEntity user = getCurrentUser();

        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new IllegalArgumentException("Old password incorrect");
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    /**
     *
     * @param userId
     * @param roles
     * @param permissions
     */
    @Override
    public void assignRoles(Long userId, List<String> roles, List<String> permissions) {

    }

    /**
     *
     * @param userId
     * @param enabled
     */
    @Override
    public void changeStatus(Long userId, boolean enabled) {
        UserEntity user = getUserOrThrow(userId);
        user.setEnabled(enabled);
        userRepository.save(user);
    }

    @Override
    public void assignRole(Long userId, Long roleId) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        RoleEntity role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        user.setRole(role);
        userRepository.save(user);
    }

    @Override
    public boolean isUserExisted(Long id) {
        return userRepository.existsById(id);
    }


    /**
     *
     * @param id
     * @return
     */
    private UserEntity getUserOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    /**
     *
     * @return
     */
    private UserEntity getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Current user not found"));
    }

    public void updateUserStatus(Long id, boolean enabled) {

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setEnabled(enabled);

        userRepository.save(user);
    }

    @Override
    public void save(UserEntity user) {
        userRepository.save(user);
    }

    @Override
    public boolean isExistedByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    public DashboardResponse getDashboard() {

        long totalUsers = userRepository.countUsers(null, null);
        long activeUsers = userRepository.countUsers(true, null);
        long inactiveUsers = userRepository.countUsers(false, null);
        long adminUsers = userRepository.countUsers(null, "ADMIN");

        long totalRoles = roleRepository.countRoles(null);

        return DashboardResponse.builder()
                .totalUsers(totalUsers)
                .activeUsers(activeUsers)
                .inactiveUsers(inactiveUsers)
                .adminUsers(adminUsers)
                .totalRoles(totalRoles)
                .build();
    }
}
