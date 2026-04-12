package vn.edu.fpt.bdbp.authservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import vn.edu.fpt.bdbp.authservice.client.UnitClient;
import vn.edu.fpt.bdbp.authservice.dto.DashboardResponse;
import vn.edu.fpt.bdbp.authservice.dto.UnitDTO;
import vn.edu.fpt.bdbp.authservice.dto.UpdateUserRequest;
import vn.edu.fpt.bdbp.authservice.dto.UserResponse;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;
import vn.edu.fpt.bdbp.authservice.repository.RoleRepository;
import vn.edu.fpt.bdbp.authservice.repository.UserRepository;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock private UserRepository userRepository;
    @Mock private RoleRepository roleRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private UnitClient unitClient;
    @Mock private MessageUtil messageUtil;

    @InjectMocks
    private UserServiceImpl userService;

    private UserEntity user;
    private UpdateUserRequest updateRequest;

    @BeforeEach
    void setUp() {
        user = new UserEntity();
        user.setId(1L);
        user.setUsername("testuser");

        updateRequest = new UpdateUserRequest();
        updateRequest.setFullName("Nguyen Van A");
        updateRequest.setPhone("0987654321");
        updateRequest.setEnabled(true);
        updateRequest.setUnitId(10L);
        updateRequest.setRoleId(2L);
    }

    @Test
    void getDashboard_ShouldReturnCorrectData() {
        when(userRepository.countUsers(null, null)).thenReturn(100L);
        when(userRepository.countUsers(true, null)).thenReturn(80L);
        when(userRepository.countUsers(false, null)).thenReturn(20L);
        when(userRepository.countUsers(null, "ADMIN")).thenReturn(5L);
        when(roleRepository.countRoles(null)).thenReturn(12L);

        DashboardResponse dashboard = userService.getDashboard();

        assertThat(dashboard.getTotalUsers()).isEqualTo(100);
        assertThat(dashboard.getActiveUsers()).isEqualTo(80);
        assertThat(dashboard.getAdminUsers()).isEqualTo(5);
    }

    @Test
    void updateUser_Success() {
        RoleEntity role = new RoleEntity();
        role.setId(2L);
        UnitDTO unitDTO = new UnitDTO();
        unitDTO.setId(10L);
        unitDTO.setName("Test Unit");
        unitDTO.setCode("TEST");

        ApiResponse<UnitDTO> apiResponse = ApiResponse.success(unitDTO);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(roleRepository.findById(2L)).thenReturn(Optional.of(role));

        // ← Sửa ở đây
        lenient().when(unitClient.getUnitById(10L)).thenReturn(apiResponse);

        UserResponse response = userService.updateUser(1L, updateRequest);

        assertThat(response).isNotNull();
        verify(userRepository).save(user);
    }

    @Test
    void getAllUsers_ShouldReturnPagedResponse() {
        Page<UserEntity> page = new PageImpl<>(List.of(user));
        when(userRepository.findAll(any(PageRequest.class))).thenReturn(page);

        Page<UserResponse> result = userService.getAllUsers(0, 10);

        assertNotNull(result);
        assertEquals(1, result.getContent().size());
        assertEquals("testuser", result.getContent().get(0).getUsername());
    }

    @Test
    void updateUser_UserNotFound_ShouldThrowException() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());
        when(messageUtil.getMessage(anyString())).thenReturn("User not found");

        assertThrows(BadRequestException.class, () -> userService.updateUser(1L, updateRequest));
    }

    @Test
    void updateUser_RoleNotFound_ShouldThrowException() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(roleRepository.findById(anyLong())).thenReturn(Optional.empty());
        when(messageUtil.getMessage(anyString())).thenReturn("Role not found");

        assertThrows(BadRequestException.class, () -> userService.updateUser(1L, updateRequest));
    }

}