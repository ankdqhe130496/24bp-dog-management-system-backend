package vn.edu.fpt.bdbp.vetservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AppointmentRequest {
    private String dogCode;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")// Mã chó để tìm MedicalRecord
    private LocalDateTime time;     // Thời gian hẹn
    private String reason;          // Lý do khám
    private String doctorName;      // Tên bác sĩ (nếu có)
}