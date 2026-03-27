package vn.edu.fpt.bdbp.authservice.util;

import vn.edu.fpt.bdbp.authservice.dto.PermissionResponse;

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
    public static final List<PermissionResponse> ADMIN_PERMISSIONS = List.of(

            new PermissionResponse(++i, "ADMIN_ACCESS", "ADMIN", "ACCESS",   "vào màn hình admin"),
            // USER
            new PermissionResponse(++i, "USER_VIEW", "USER", "VIEW",   "Tạo người dùng"),
            new PermissionResponse(++i, "USER_CREATE", "USER", "CREATE",   "Cập nhật người dùng"),
            new PermissionResponse(++i, "USER_UPDATE", "USER", "UPDATE",   "Xoá người dùng"),


            // ROLE
            new PermissionResponse(++i, "ROLE_VIEW", "ROLE", "VIEW",   "Xem role"),
            new PermissionResponse(++i, "ROLE_MANAGE", "ROLE", "MANAGE",   "Quản lý role"),
            new PermissionResponse(++i, "PERMISSION_VIEW", "PERMISSION", "VIEW",   "Xem role"),

            // SYSTEM
            new PermissionResponse(++i, "SYSTEM_CONFIG", "SYSTEM", "CONFIG",   "Cấu hình hệ thống"),

            //DRUG
            new PermissionResponse(++i, "DRUG_VIEW", "DRUG", "VIEW",   "Xem thuốc"),
            new PermissionResponse(++i, "DRUG_UPDATE", "DRUG", "UPDATE",   "Cập nhật Thuốc"),
            new PermissionResponse(++i, "DRUG_CREATE", "DRUG", "CREATE",   "Thêm thuốc mới"),

            //MEDICAL-RECORD
            new PermissionResponse(++i, "MEDICAL_RECORD_VIEW", "MEDICAL_RECORD", "VIEW",   "Xem bệnh án"),
            new PermissionResponse(++i, "MEDICAL_RECORD_UPDATE", "MEDICAL_RECORD", "UPDATE",   "Cập nhật bệnh án"),
            new PermissionResponse(++i, "MEDICAL_RECORD_CREATE", "MEDICAL_RECORD", "CREATE",   "Thêm bệnh án mới"),

            //VACCINATION
            new PermissionResponse(++i, "VACCINATION_VIEW", "VACCINATION", "VIEW",   "Xem danh sách tiêm phòng vaccine"),
            new PermissionResponse(++i, "VACCINATION_UPDATE", "VACCINATION", "UPDATE",   "Cập nhật tiêm phòng vaccine"),
            new PermissionResponse(++i, "VACCINATION_CREATE", "VACCINATION", "CREATE",   "Thêm tiêm phòng vaccine mới"),

            //DEWORMING
            new PermissionResponse(++i, "DEWORMING_VIEW", "DEWORMING", "VIEW",   "Xem danh sách tẩy ký sinh trùng"),
            new PermissionResponse(++i, "DEWORMING_UPDATE", "DEWORMING", "UPDATE",   "Cập nhật tẩy ký sinh trùng"),
            new PermissionResponse(++i, "DEWORMING_CREATE", "DEWORMING", "CREATE",   "Thêm tẩy ký sinh trùng mới"),

            //VISIT
            new PermissionResponse(++i, "VISIT_VIEW", "VISIT", "VIEW",   "Xem danh sách số lần khám"),
            new PermissionResponse(++i, "VISIT_UPDATE", "VISIT", "UPDATE",   "Cập nhật lần khám"),
            new PermissionResponse(++i, "VISIT_CREATE", "VISIT", "CREATE",   "Thêm lần khám mới"),

            //APPOINTMENTS
            new PermissionResponse(++i, "APPOINTMENTS_VIEW", "APPOINTMENTS", "VIEW", "Xem danh sách lịch khám"),
            new PermissionResponse(++i, "APPOINTMENTS_CREATE", "APPOINTMENTS", "CREATE", "Thêm lịch khám mới"),
            new PermissionResponse(++i, "APPOINTMENTS_UPDATE", "APPOINTMENTS", "UPDATE", "Cập nhật trạng thái lịch khám"),
            new PermissionResponse(++i, "APPOINTMENTS_DELETE", "APPOINTMENTS", "DELETE", "Xoá lịch khám"),

            // DISEASE DICTIONARY (TỪ ĐIỂN BỆNH LÝ)
            new PermissionResponse(++i, "DISEASE_DICTIONARY_VIEW", "DISEASE_DICTIONARY", "VIEW", "Xem danh mục bệnh lý"),
            new PermissionResponse(++i, "DISEASE_DICTIONARY_CREATE", "DISEASE_DICTIONARY", "CREATE", "Thêm bệnh lý mới"),
            new PermissionResponse(++i, "DISEASE_DICTIONARY_UPDATE", "DISEASE_DICTIONARY", "UPDATE", "Cập nhật thông tin bệnh lý"),
            new PermissionResponse(++i, "DISEASE_DICTIONARY_DELETE", "DISEASE_DICTIONARY", "DELETE", "Xoá bệnh lý khỏi danh mục"),

            //TRAINING-SUBJECT
            new PermissionResponse(++i, "SUBJECT_VIEW", "SUBJECT", "VIEW", "Xem danh sách môn học"),
            new PermissionResponse(++i, "SUBJECT_CREATE", "SUBJECT", "CREATE", "Tạo mới môn học"),
            new PermissionResponse(++i, "SUBJECT_UPDATE", "SUBJECT", "UPDATE", "Cập nhật môn học"),

            //TRAINING - SEMESTER
            new PermissionResponse(++i, "SEMESTER_VIEW", "SEMESTER", "VIEW", "Xem danh sách khóa học"),
            new PermissionResponse(++i, "SEMESTER_CREATE", "SEMESTER", "CREATE", "Tạo mới khóa học"),
            new PermissionResponse(++i, "SEMESTER_UPDATE", "SEMESTER", "UPDATE", "Cập nhật khóa học"),

            //TRAINING - MARK TYPE
            new PermissionResponse(++i, "MARK_TYPE_VIEW", "MARK_TYPE", "VIEW", "Xem danh sách loại điểm"),
            new PermissionResponse(++i, "MARK_TYPE_CREATE", "MARK_TYPE", "CREATE", "Tạo mới loại điểm"),
            new PermissionResponse(++i, "MARK_TYPE_UPDATE", "MARK_TYPE", "UPDATE", "Cập nhật loại điểm"),

            //TRAINING - TERM-SUBJECT
            new PermissionResponse(++i, "TERM_SUBJECT_VIEW", "TERM_SUBJECT", "VIEW", "Xem môn học theo khóa"),
            new PermissionResponse(++i, "TERM_SUBJECT_CREATE", "TERM_SUBJECT", "CREATE", "Thêm môn học vào khóa"),
            new PermissionResponse(++i, "TERM_SUBJECT_UPDATE", "TERM_SUBJECT", "UPDATE", "Cập nhật môn học trong khóa"),
            new PermissionResponse(++i, "TERM_SUBJECT_DELETE", "TERM_SUBJECT", "DELETE", "Xóa môn học khỏi khóa"),
            // TRAINING - SCHEDULE
            new PermissionResponse(++i, "TRAINING_SCHEDULE_VIEW", "TRAINING_SCHEDULE", "VIEW", "Xem lịch huấn luyện"),
            new PermissionResponse(++i, "TRAINING_SCHEDULE_CREATE", "TRAINING_SCHEDULE", "CREATE", "Tạo mới lịch huấn luyện"),
            new PermissionResponse(++i, "TRAINING_SCHEDULE_UPDATE", "TRAINING_SCHEDULE", "UPDATE", "Cập nhật lịch huấn luyện"),
            new PermissionResponse(++i, "TRAINING_SCHEDULE_DELETE", "TRAINING_SCHEDULE", "DELETE", "Xoá lịch huấn luyện"),
            //TRAINING - MAJOR
            new PermissionResponse(++i, "MAJOR_VIEW", "MAJOR", "VIEW", "Xem danh sách chuyên ngành"),
            new PermissionResponse(++i, "MAJOR_CREATE", "MAJOR", "CREATE", "Tạo mới chuyên ngành"),
            new PermissionResponse(++i, "MAJOR_UPDATE", "MAJOR", "UPDATE", "Cập nhật chuyên ngành"),
            new PermissionResponse(++i, "MAJOR_DELETE", "MAJOR", "DELETE", "Xóa chuyên ngành"),

            //TRAINING - MARK ITEM
            new PermissionResponse(++i, "MARK_ITEM_VIEW", "MARK_ITEM", "VIEW", "Xem danh sách đầu điểm"),
            new PermissionResponse(++i, "MARK_ITEM_CREATE", "MARK_ITEM", "CREATE", "Tạo mới đầu điểm"),
            new PermissionResponse(++i, "MARK_ITEM_UPDATE", "MARK_ITEM", "UPDATE", "Cập nhật đầu điểm"),
            new PermissionResponse(++i, "MARK_ITEM_DELETE", "MARK_ITEM", "DELETE", "Xóa đầu điểm"),

            //TRAINING - MARK
            new PermissionResponse(++i, "MARK_VIEW", "MARK", "VIEW", "Xem điểm chi tiết"),
            new PermissionResponse(++i, "MARK_CREATE", "MARK", "CREATE", "Nhập điểm"),
            new PermissionResponse(++i, "MARK_UPDATE", "MARK", "UPDATE", "Sửa điểm"),
            new PermissionResponse(++i, "MARK_DELETE", "MARK", "DELETE", "Xóa điểm"),

            //TRAINING - GRADE REPORT
            new PermissionResponse(++i, "GRADE_REPORT_VIEW", "GRADE_REPORT", "VIEW", "Xem bảng điểm tổng kết"),
            new PermissionResponse(++i, "GRADE_REPORT_CREATE", "GRADE_REPORT", "CREATE", "Tạo bảng điểm mới"),
            new PermissionResponse(++i, "GRADE_REPORT_UPDATE", "GRADE_REPORT", "UPDATE", "Tính toán/Cập nhật bảng điểm"),
            new PermissionResponse(++i, "GRADE_REPORT_DELETE", "GRADE_REPORT", "DELETE", "Xóa bảng điểm")

    );
}