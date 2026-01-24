package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;

@Data
public class PermissionDTO {
    private Long id;
    private String name;
    private String category;
    private String action;
}
