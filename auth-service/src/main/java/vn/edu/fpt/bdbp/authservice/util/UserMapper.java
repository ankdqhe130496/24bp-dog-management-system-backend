package vn.edu.fpt.bdbp.authservice.util;

import vn.edu.fpt.bdbp.authservice.dto.RoleResponse;
import vn.edu.fpt.bdbp.authservice.dto.RoleDTOIgnorePermisson;
import vn.edu.fpt.bdbp.authservice.dto.UserResponse;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;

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
    public static UserResponse toDTO(UserEntity user) {
        UserResponse dto = new UserResponse();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEnabled(user.isEnabled());
        dto.setFullName(user.getFullName());
        dto.setPhone(user.getPhone());
        RoleEntity role = user.getRole();
        if (role != null) {

            RoleDTOIgnorePermisson roleDTO = new RoleDTOIgnorePermisson();
            roleDTO.setId(role.getId());
            roleDTO.setName(role.getName());

            dto.setRole(roleDTO);
        }

        return dto;
    }

}
