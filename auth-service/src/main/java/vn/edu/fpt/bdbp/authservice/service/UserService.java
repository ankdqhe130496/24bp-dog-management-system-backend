package vn.edu.fpt.bdbp.authservice.service;

import org.springframework.data.domain.Page;
import vn.edu.fpt.bdbp.authservice.dto.DashboardResponse;
import vn.edu.fpt.bdbp.authservice.dto.UpdateUserRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserResponse;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
public interface UserService {

    Page<UserResponse> getAllUsers(int page, int size);

    UserResponse updateUser(Long id, UpdateUserRequest request);

    void changePassword(Long userId, String newPassword);

    void assignRole(Long userId, Long roleId);

    void updateStatus(Long userId, boolean enabled);

    boolean existsById(Long userId);

    boolean existsByUsername(String targetUsername);

    void save(UserEntity user);

    DashboardResponse getDashboard();
}