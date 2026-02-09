    package vn.edu.fpt.bdbp.authservice.util;

    import vn.edu.fpt.bdbp.authservice.dto.PermissionDTO;

    import java.util.List;
    /**
     * CREATE BY: AnKDQ
     * CREATE DATE: 25/01/2026
     * UPDATE BY: ANKDQ
     * UPDATE DATE: 06/02/2026
     */
    public final class PermissionConstants {

        private PermissionConstants() {}
        private static long i=1;
        public static final List<PermissionDTO> ADMIN_PERMISSIONS = List.of(
                // USER
                new PermissionDTO(++i, "USER_VIEW", "USER", "VIEW",   "Tạo người dùng"),
                new PermissionDTO(++i, "USER_CREATE", "USER", "CREATE",   "Cập nhật người dùng"),
                new PermissionDTO(++i, "USER_UPDATE", "USER", "UPDATE",   "Xoá người dùng"),


                // ROLE
                new PermissionDTO(++i, "ROLE_VIEW", "ROLE", "VIEW",   "Xem role"),
                new PermissionDTO(++i, "ROLE_MANAGE", "MANAGE", "MANAGE",   "Quản lý role"),

                // SYSTEM
                new PermissionDTO(++i, "SYSTEM_CONFIG", "SYSTEM", "CONFIG",   "Cấu hình hệ thống"),

                //DRUG
                new PermissionDTO(++i, "DRUG_VIEW", "DRUG", "VIEW",   "Xem thuốc"),
                new PermissionDTO(++i, "DRUG_UPDATE", "DRUG", "UPDATE",   "Cập nhật Thuốc"),
                new PermissionDTO(++i, "DRUG_CREATE", "DRUG", "CREATE",   "Thêm thuốc mới"),

                //TRAINING
                new PermissionDTO(++i, "SUBJECT_VIEW", "SUBJECT", "VIEW", "Xem danh sách môn học"),
                new PermissionDTO(++i, "SUBJECT_CREATE", "SUBJECT", "CREATE", "Tạo mới môn học"),
                new PermissionDTO(++i, "SUBJECT_UPDATE", "SUBJECT", "UPDATE", "Cập nhật môn học"),
                new PermissionDTO(++i, "SUBJECT_DELETE", "SUBJECT", "DELETE", "Xóa môn học")
        );
    }