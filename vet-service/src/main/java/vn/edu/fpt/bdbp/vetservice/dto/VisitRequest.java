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

    // Hứng Object MedicalRecord { id: ... } từ FE
    private MedicalRecordIdRequest medicalRecord;

    // Hứng danh sách thuốc
    private List<PrescriptionRequest> prescriptions;

    @Data
    public static class MedicalRecordIdRequest {
        private Integer id;
    }

    @Data
    public static class PrescriptionRequest {
        private String drugCode;
        private Integer quantity;
    }
}
