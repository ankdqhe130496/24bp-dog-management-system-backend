package vn.edu.fpt.bdbp.authservice.util;

import vn.edu.fpt.bdbp.authservice.dto.RoleDetailResponse;
import vn.edu.fpt.bdbp.authservice.dto.RoleResponse;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;

public class RoleMapper {
    public static RoleResponse toDTO(RoleEntity role){
        RoleResponse dto = new RoleResponse();
        dto.setId(role.getId());
        dto.setName(role.getName());
        return dto;
    }
    public static RoleDetailResponse toRoleDetailResponse(RoleEntity role){
        RoleDetailResponse dto = new RoleDetailResponse();
        dto.setId(role.getId());
        dto.setName(role.getName());
        dto.setPermissions(role.getPermissions().stream().map(PermissionMapper::toDTO).toList());
        return dto;
    }
}
