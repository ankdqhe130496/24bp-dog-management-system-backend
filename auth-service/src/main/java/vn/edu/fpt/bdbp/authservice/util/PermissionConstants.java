package vn.edu.fpt.bdbp.authservice.util;

import vn.edu.fpt.bdbp.authservice.dto.PermissionDTO;

import java.util.List;

public final class PermissionConstants {

    private PermissionConstants() {}

    public static final List<PermissionDTO> ADMIN_PERMISSIONS = List.of(
            // USER
            new PermissionDTO(1L, "USER_VIEW", "USER", "VIEW",   "Tạo người dùng"),
            new PermissionDTO(2L, "USER_CREATE", "USER", "CREATE",   "Cập nhật người dùng"),
            new PermissionDTO(3L, "USER_UPDATE", "USER", "UPDATE",   "Xoá người dùng"),


            // ROLE
            new PermissionDTO(4L, "ROLE_VIEW", "ROLE", "VIEW",   "Xem role"),
            new PermissionDTO(5L, "ROLE_MANAGE", "MANAGE", "MANAGE",   "Quản lý role"),

            // SYSTEM
            new PermissionDTO(6L, "SYSTEM_CONFIG", "SYSTEM", "CONFIG",   "Cấu hình hệ thống"),

            //DRUG
             new PermissionDTO(7L, "DRUG_VIEW", "DRUG", "VIEW",   "Tạo người dùng"),
            new PermissionDTO(8L, "DRUG_UPDATE", "DRUG", "UPDATE",   "Cập nhật Thuốc")
    );
}