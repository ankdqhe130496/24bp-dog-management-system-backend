package vn.edu.fpt.bdbp.authservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.dto.UserDTO;
import vn.edu.fpt.bdbp.authservice.repository.UserRepository;
import vn.edu.fpt.bdbp.authservice.util.UserMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public interface UserService {

    private final UserRepository userRepository;

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toDTO)
                .toList();
    }
}
