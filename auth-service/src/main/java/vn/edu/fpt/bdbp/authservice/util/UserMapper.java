package vn.edu.fpt.bdbp.authservice.util;

import vn.edu.fpt.bdbp.authservice.dto.PermissionDTO;
import vn.edu.fpt.bdbp.authservice.dto.RoleDTO;
import vn.edu.fpt.bdbp.authservice.dto.UserDTO;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;

import java.util.stream.Collectors;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
public class UserMapper {
    /**
     *
     * @param user
     * @return
     */
    public static UserDTO toDTO(UserEntity user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEnabled(user.isEnabled());
        dto.setFullName(user.getFullName());
        dto.setPhone(user.getPhone());
        RoleEntity role = user.getRole();
        if (role != null) {

            RoleDTO roleDTO = new RoleDTO();
            roleDTO.setId(role.getId());
            roleDTO.setName(role.getName());

            roleDTO.setPermissions(
                    role.getPermissions().stream().map(p -> {
                        PermissionDTO pd = new PermissionDTO();
                        pd.setId(p.getId());
                        pd.setName(p.getName());
                        pd.setCategory(p.getCategory());
                        pd.setAction(p.getAction());
                        return pd;
                    }).collect(Collectors.toSet())
            );

            dto.setRole(roleDTO);
        }

        return dto;
    }
}
