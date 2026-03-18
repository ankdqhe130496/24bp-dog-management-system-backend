package vn.edu.fpt.bdbp.authservice.util;

import vn.edu.fpt.bdbp.authservice.dto.PermissionResponse;
import vn.edu.fpt.bdbp.authservice.dto.RoleResponse;
import vn.edu.fpt.bdbp.authservice.entity.PermissionEntity;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;

public class PermissionMapper {
    public static PermissionResponse toDTO(PermissionEntity permission){
        PermissionResponse dto = new PermissionResponse();
        dto.setId(permission.getId());
        dto.setName(permission.getName());
        dto.setCategory(permission.getCategory());
        dto.setAction(permission.getAction());
        dto.setDescription(permission.getDescription());
        return dto;
    }
}
