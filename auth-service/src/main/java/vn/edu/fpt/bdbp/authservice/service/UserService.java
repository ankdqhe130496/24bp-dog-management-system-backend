package vn.edu.fpt.bdbp.authservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.dto.UserDTO;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;
import vn.edu.fpt.bdbp.authservice.repository.UserRepository;
import vn.edu.fpt.bdbp.authservice.util.UserMapper;

import java.util.List;

@Service
public interface UserService {

    List<UserDTO> getAllUsers();

    UserDTO updateUser(Long id, UserDTO dto);

    void changePassword(Long userId, String newPassword);

    void changeMyPassword(String oldPassword, String newPassword);

    void assignRoles(Long userId, List<String> roles, List<String> permissions);

    void changeStatus(Long userId, boolean enabled);

}
