package vn.edu.fpt.bdbp.authservice.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.dto.UserDTO;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;
import vn.edu.fpt.bdbp.authservice.repository.UserRepository;
import vn.edu.fpt.bdbp.authservice.service.UserService;
import vn.edu.fpt.bdbp.authservice.util.UserMapper;

import java.util.List;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     *
     * @return
     */
    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toDTO)
                .toList();
    }



    /**
     *
     * @param id
     * @param dto
     * @return
     */
    @Override
    public UserDTO updateUser(Long id, UserDTO dto) {
        UserEntity user = getUserOrThrow(id);

        user.setFullName(dto.getFullName());
        user.setPhone(dto.getPhone());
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

    /* ================= HELPER ================= */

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
}
