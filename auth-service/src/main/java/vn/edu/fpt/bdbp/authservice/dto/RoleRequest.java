package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;

import java.util.Set;

@Data
public class RoleRequest {

    private String name;

    private Set<Long> permissionIds;
}