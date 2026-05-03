package vn.edu.fpt.bdbp.authservice.util;

import vn.edu.fpt.bdbp.authservice.dto.PermissionResponse;

import java.util.List;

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
            new PermissionResponse(++i, "SCORE_UPDATE", "SCORE", "UPDATE", "Cập nhật điểm lẻ"),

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
            new PermissionResponse(++i, "SLOT_CREATE", "SLOT", "CREATE", "Tạo tiết học"),

            // DOG MODULE
            new PermissionResponse(++i, "DOG_VIEW", "DOG", "VIEW", "Xem danh sách và chi tiết chó, lịch sử"),
            new PermissionResponse(++i, "DOG_CREATE", "DOG", "CREATE", "Tạo chó mới"),
            new PermissionResponse(++i, "DOG_UPDATE", "DOG", "UPDATE", "Cập nhật chó, trạng thái, cặp đôi, sẵn sàng phối"),
            new PermissionResponse(++i, "BREED_VIEW", "BREED", "VIEW", "Xem giống chó"),
            new PermissionResponse(++i, "BREED_CREATE", "BREED", "CREATE", "Thêm giống chó"),
            new PermissionResponse(++i, "BREED_UPDATE", "BREED", "UPDATE", "Cập nhật giống chó"),
            new PermissionResponse(++i, "BREED_DELETE", "BREED", "DELETE", "Xóa giống chó"),
            new PermissionResponse(++i, "DOG_STATUS_VIEW", "DOG_STATUS", "VIEW", "Xem trạng thái chó (danh mục)"),
            new PermissionResponse(++i, "DOG_STATUS_CREATE", "DOG_STATUS", "CREATE", "Thêm trạng thái chó"),
            new PermissionResponse(++i, "DOG_STATUS_UPDATE", "DOG_STATUS", "UPDATE", "Cập nhật trạng thái chó"),
            new PermissionResponse(++i, "DOG_STATUS_DELETE", "DOG_STATUS", "DELETE", "Xóa trạng thái chó"),
            new PermissionResponse(++i, "COUPLE_VIEW", "COUPLE", "VIEW", "Xem cặp đôi, ứng viên phối"),
            new PermissionResponse(++i, "COUPLE_CREATE", "COUPLE", "CREATE", "Tạo cặp đôi"),
            new PermissionResponse(++i, "COUPLE_UPDATE", "COUPLE", "UPDATE", "Cập nhật trạng thái cặp đôi"),
            new PermissionResponse(++i, "ACHIEVEMENT_VIEW", "ACHIEVEMENT", "VIEW", "Xem thành tích chó"),
            new PermissionResponse(++i, "ACHIEVEMENT_CREATE", "ACHIEVEMENT", "CREATE", "Thêm thành tích"),
            new PermissionResponse(++i, "ACHIEVEMENT_UPDATE", "ACHIEVEMENT", "UPDATE", "Cập nhật thành tích"),
            new PermissionResponse(++i, "ACHIEVEMENT_DELETE", "ACHIEVEMENT", "DELETE", "Xóa thành tích"),
            new PermissionResponse(++i, "CRITERIA_VIEW", "CRITERIA", "VIEW", "Xem tiêu chí đánh giá"),
            new PermissionResponse(++i, "CRITERIA_CREATE", "CRITERIA", "CREATE", "Thêm tiêu chí"),
            new PermissionResponse(++i, "CRITERIA_UPDATE", "CRITERIA", "UPDATE", "Cập nhật tiêu chí"),
            new PermissionResponse(++i, "CRITERIA_DELETE", "CRITERIA", "DELETE", "Xóa tiêu chí"),
            new PermissionResponse(++i, "DOG_CRITERIA_VIEW", "DOG_CRITERIA", "VIEW", "Xem tiêu chí gán cho chó"),
            new PermissionResponse(++i, "DOG_CRITERIA_CREATE", "DOG_CRITERIA", "CREATE", "Gán tiêu chí cho chó"),
            new PermissionResponse(++i, "DOG_CRITERIA_UPDATE", "DOG_CRITERIA", "UPDATE", "Cập nhật điểm tiêu chí chó"),
            new PermissionResponse(++i, "DOG_CRITERIA_DELETE", "DOG_CRITERIA", "DELETE", "Bỏ gán tiêu chí chó"),
            new PermissionResponse(++i, "FEEDING_VIEW", "FEEDING", "VIEW", "Xem kế hoạch ăn, thống kê"),
            new PermissionResponse(++i, "FEEDING_CREATE", "FEEDING", "CREATE", "Tạo kế hoạch, bữa ăn, gán khẩu phần"),
            new PermissionResponse(++i, "FEEDING_UPDATE", "FEEDING", "UPDATE", "Cập nhật kế hoạch ăn, kích hoạt"),
            new PermissionResponse(++i, "FEEDING_DELETE", "FEEDING", "DELETE", "Xóa bữa ăn, món trong kế hoạch"),
            new PermissionResponse(++i, "MEASUREMENT_VIEW", "MEASUREMENT", "VIEW", "Xem đo lường chó"),
            new PermissionResponse(++i, "MEASUREMENT_CREATE", "MEASUREMENT", "CREATE", "Thêm đo lường chó"),
            new PermissionResponse(++i, "PHOTO_VIEW", "PHOTO", "VIEW", "Xem ảnh chó"),
            new PermissionResponse(++i, "PHOTO_CREATE", "PHOTO", "CREATE", "Upload ảnh chó")

    );
}