package vn.edu.fpt.bdbp.authservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import vn.edu.fpt.bdbp.authservice.entity.PermissionEntity;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;
import vn.edu.fpt.bdbp.authservice.repository.UserRepository;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserDetailsServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private MessageUtil messageUtil;

    @InjectMocks
    private UserDetailsServiceImpl userDetailsService;

    private UserEntity userEntity;

    @BeforeEach
    void setUp() {
        RoleEntity role = new RoleEntity();
        role.setName("ADMIN");

        PermissionEntity perm1 = new PermissionEntity();
        perm1.setName("USER_READ");
        PermissionEntity perm2 = new PermissionEntity();
        perm2.setName("USER_WRITE");

        role.setPermissions(Set.of(perm1, perm2));

        userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("admin");
        userEntity.setPassword("encodedPassword");
        userEntity.setEnabled(true);
        userEntity.setRole(role);
    }

    @Test
    void loadUserByUsername_Success() {
        when(userRepository.findByUsername("admin")).thenReturn(Optional.of(userEntity));
        // ← XÓA dòng when(messageUtil.getMessage...) ở đây vì không dùng trong success path

        UserDetails userDetails = userDetailsService.loadUserByUsername("admin");

        assertNotNull(userDetails);
        assertEquals("admin", userDetails.getUsername());
        assertTrue(userDetails.isEnabled());
        assertEquals(3, userDetails.getAuthorities().size());
    }

    @Test
    void loadUserByUsername_UserNotFound_ShouldThrowException() {
        when(userRepository.findByUsername("unknown")).thenReturn(Optional.empty());
        when(messageUtil.getMessage(anyString())).thenReturn("User does not exist");

        assertThrows(BadRequestException.class, () ->
                userDetailsService.loadUserByUsername("unknown"));
    }

    @Test
    void loadUserByUsername_UserHasNoRole_ShouldReturnEmptyAuthorities() {
        userEntity.setRole(null); // Giả lập user không có role
        when(userRepository.findByUsername("admin")).thenReturn(Optional.of(userEntity));

        UserDetails userDetails = userDetailsService.loadUserByUsername("admin");

        assertTrue(userDetails.getAuthorities().isEmpty());
    }

    @Test
    void loadUserByUsername_AuthoritiesMapping_ShouldHaveCorrectPrefixes() {
        when(userRepository.findByUsername("admin")).thenReturn(Optional.of(userEntity));

        UserDetails userDetails = userDetailsService.loadUserByUsername("admin");

        // Kiểm tra xem có ROLE_ADMIN và các permission nguyên bản không
        boolean hasRoleAdmin = userDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        boolean hasUserRead = userDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("USER_READ"));

        assertTrue(hasRoleAdmin, "Should have ROLE_ADMIN");
        assertTrue(hasUserRead, "Should have USER_READ");
    }
}