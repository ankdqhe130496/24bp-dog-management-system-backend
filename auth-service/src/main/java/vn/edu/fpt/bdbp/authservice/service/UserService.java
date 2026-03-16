package vn.edu.fpt.bdbp.authservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.dto.DashboardResponse;
import vn.edu.fpt.bdbp.authservice.dto.UpdateUserRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserDTO;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;
import vn.edu.fpt.bdbp.authservice.repository.UserRepository;
import vn.edu.fpt.bdbp.authservice.util.UserMapper;

import java.util.List;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
@Service
public interface UserService {

    Page<UserDTO> getAllUsers(int page, int size);

    UserDTO updateUser(Long id, UpdateUserRequest dto);

    void changePassword(Long userId, String newPassword);

    void changeMyPassword(String oldPassword, String newPassword);

    void assignRoles(Long userId, List<String> roles, List<String> permissions);

    void changeStatus(Long userId, boolean enabled);

    void assignRole(Long userId, Long roleId);

    boolean isUserExisted(Long id);

    void updateUserStatus(Long id, boolean enabled);

    void save(UserEntity user);

    boolean isExistedByUsername(String username);

    DashboardResponse getDashboard();
}
