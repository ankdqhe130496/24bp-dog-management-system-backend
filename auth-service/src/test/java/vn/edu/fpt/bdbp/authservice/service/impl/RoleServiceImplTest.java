package vn.edu.fpt.bdbp.authservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.authservice.dto.RoleRequest;
import vn.edu.fpt.bdbp.authservice.entity.PermissionEntity;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.repository.PermissionRepository;
import vn.edu.fpt.bdbp.authservice.repository.RoleRepository;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RoleServiceImplTest {

    @Mock private RoleRepository roleRepository;
    @Mock private PermissionRepository permissionRepository;
    @Mock private MessageUtil messageUtil;

    @InjectMocks
    private RoleServiceImpl roleService;

    @Test
    void createRole_Success() {
        RoleRequest request = new RoleRequest();
        request.setName("MANAGER");
        request.setPermissionIds(Set.of(1L, 2L));

        when(permissionRepository.findAllById(any())).thenReturn(List.of(new PermissionEntity(), new PermissionEntity()));

        RoleEntity role = roleService.createRole(request);

        assertNotNull(role);
        verify(roleRepository).save(any(RoleEntity.class));
    }

    @Test
    void updateRole_Success() {
        RoleRequest request = new RoleRequest();
        request.setName("UPDATED_ROLE");
        request.setPermissionIds(new HashSet<>(List.of(1L)));

        RoleEntity existingRole = new RoleEntity();
        existingRole.setId(1L);

        when(roleRepository.findById(1L)).thenReturn(Optional.of(existingRole));
        when(permissionRepository.findAllById(any())).thenReturn(List.of(new PermissionEntity()));

        RoleEntity updated = roleService.updateRole(1L, request);

        assertEquals("UPDATED_ROLE", updated.getName());
        verify(roleRepository).save(existingRole);
    }

    @Test
    void getAllRoles_ShouldReturnList() {
        when(roleRepository.findAll()).thenReturn(List.of(new RoleEntity(), new RoleEntity()));

        List<RoleEntity> roles = roleService.getAllRoles();

        assertEquals(2, roles.size());
        verify(roleRepository, times(1)).findAll();
    }

    @Test
    void deleteRole_Success() {
        RoleEntity role = new RoleEntity();
        role.setId(1L);
        when(roleRepository.findById(1L)).thenReturn(Optional.of(role));

        roleService.deleteRole(1L);

        verify(roleRepository, times(1)).delete(role);
    }

    @Test
    void deleteRole_NotFound_ShouldThrowException() {
        when(roleRepository.findById(1L)).thenReturn(Optional.empty());
        when(messageUtil.getMessage(anyString())).thenReturn("Role not found");

        assertThrows(RuntimeException.class, () -> roleService.deleteRole(1L));
    }

    @Test
    void assignPermissions_Success() {
        RoleEntity role = new RoleEntity();
        role.setId(1L);
        Set<Long> permIds = Set.of(10L, 11L);

        when(roleRepository.findById(1L)).thenReturn(Optional.of(role));
        when(permissionRepository.findAllById(permIds)).thenReturn(List.of(new PermissionEntity()));

        RoleEntity result = roleService.assignPermissions(1L, permIds);

        assertNotNull(result);
        verify(roleRepository).save(role);
    }
}