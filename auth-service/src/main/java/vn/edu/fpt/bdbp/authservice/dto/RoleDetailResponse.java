package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor

public class RoleDetailResponse {
    private Long id;
    private String name;
    private List<PermissionResponse> permissions;

}
