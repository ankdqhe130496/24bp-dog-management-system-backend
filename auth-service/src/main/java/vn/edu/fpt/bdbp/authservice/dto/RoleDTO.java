package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;

import java.util.Set;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
@Data
public class RoleDTO {
    private Long id;
    private String name;
    private Set<PermissionDTO> permissions;
}