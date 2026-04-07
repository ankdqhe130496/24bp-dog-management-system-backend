package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class VisitRequest {
    private LocalDate visitDate;
    private String veterinarian;
    private String diseaseName;
    private String symptoms;
    private String note;
    private LocalDate nextDueDate;

    // --- BỔ SUNG THEO TÀI LIỆU Y KHOA ---
    private String surgicalProcedure; // Ghi nhận thủ thuật (Khâu, nẹp, nắn khớp...) [cite: 250, 252, 273, 281]
    private Integer diseaseDictionaryId; // Link tới từ điển bệnh lý [cite: 1, 5, 26, 38]

    private MedicalRecordIdRequest medicalRecord;
    private List<PrescriptionRequest> prescriptions;

    @Data
    public static class MedicalRecordIdRequest {
        private Integer id;
    }

    @Data
    public static class PrescriptionRequest {
        private String drugCode;
        private Integer quantity;
        private String dosage;      // Thêm để FE gửi lên
        private String usageRoute;  // Thêm để FE gửi lên
        private String frequency;   // Thêm để FE gửi lên
    }
}