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
            new PermissionResponse(++i, "SUBJECT_DELETE", "SUBJECT", "DELETE", "Xóa môn học"),
            new PermissionResponse(++i, "SUBJECT_ASSIGN", "SUBJECT", "ASSIGN", "Chọn môn học"),

            //TRAINING - SEMESTER
            new PermissionResponse(++i, "SEMESTER_VIEW", "SEMESTER", "VIEW", "Xem danh sách khóa học"),
            new PermissionResponse(++i, "SEMESTER_CREATE", "SEMESTER", "CREATE", "Tạo mới khóa học"),
            new PermissionResponse(++i, "SEMESTER_UPDATE", "SEMESTER", "UPDATE", "Cập nhật khóa học"),

            //TRAINING - COMPONENT
            new PermissionResponse(++i, "SCORE_COMPONENT_VIEW", "SCORE_COMPONENT", "VIEW", "Xem danh sách loại điểm"),

            //TRAINING - MAJOR
            new PermissionResponse(++i, "MAJOR_VIEW", "MAJOR", "VIEW", "Xem danh sách chuyên ngành"),
            new PermissionResponse(++i, "MAJOR_CREATE", "MAJOR", "CREATE", "Tạo mới chuyên ngành"),
            new PermissionResponse(++i, "MAJOR_ASSIGN", "MAJOR", "ASSIGN", "Chọn chuyên ngành"),

            //TRAINING - GRADE
            new PermissionResponse(++i, "GRADE_VIEW", "GRADE", "VIEW", "Xem bảng điểm"),
            new PermissionResponse(++i, "GRADE_CREATE", "GRADE", "CREATE", "Thêm bảng điểm"),
            new PermissionResponse(++i, "GRADE_REQUEST_VIEW", "GRADE_REQUEST", "VIEW", "Xem yêu cầu"),
            new PermissionResponse(++i, "GRADE_REQUEST_CONFIRM", "GRADE_REQUEST", "CONFIRM", "Xác nhận yêu cầu"),
            new PermissionResponse(++i, "GRADE_REQUEST_APPROVE", "GRADE_REQUEST", "APPROVE", "Duyệt yêu cầu"),
            new PermissionResponse(++i, "GRADE_REQUEST_REJECT", "GRADE_REQUEST", "REJECT", "Hủy yêu cầu"),

            // TRAINING - SCORE
            new PermissionResponse(++i, "SCORE_VIEW", "SCORE", "VIEW", "Xem điểm"),
            new PermissionResponse(++i, "SCORE_CREATE", "SCORE", "CREATE", "Thêm điểm"),

            //TRAINING - TIMETABLE ITEM
            new PermissionResponse(++i, "TIMETABLE_VIEW", "TIMETABLE", "VIEW", "Xem thời khóa"),
            new PermissionResponse(++i, "TIMETABLE_CREATE", "TIMETABLE", "CREATE", "Tạo lịch học"),
            new PermissionResponse(++i, "TIMETABLE_UPDATE", "TIMETABLE", "UPDATE", "Cập nhật lịch học"),
            new PermissionResponse(++i, "TIMETABLE_DELETE", "TIMETABLE", "DELETE", "Xóa lịch học"),

            //TRAINING - SYLLABUS
            new PermissionResponse(++i, "SYLLABUS_VIEW", "SYLLABUS", "VIEW", "Xem giáo trình"),
            new PermissionResponse(++i, "SYLLABUS_CREATE", "SYLLABUS", "CREATE", "Tạo giáo trình"),
            new PermissionResponse(++i, "SYLLABUS_UPDATE", "SYLLABUS", "UPDATE", "Sửa giáo trình"),
            new PermissionResponse(++i, "SYLLABUS_DELETE", "SYLLABUS", "DELETE", "Xóa giáo trình"),
            new PermissionResponse(++i, "SYLLABUS_ACTIVATE", "SYLLABUS", "ACTIVATE", "Vô hiệu hóa giáo trình"),
            new PermissionResponse(++i, "SYLLABUS_ASSIGN", "SYLLABUS", "ASSIGN", "Chọn giáo trình"),

            //TRAINING - SLOT
            new PermissionResponse(++i, "SLOT_VIEW", "SLOT", "VIEW", "Xem tiết học"),
            new PermissionResponse(++i, "SLOT_CREATE", "SLOT", "CREATE", "Tạo tiết học")

    );
}