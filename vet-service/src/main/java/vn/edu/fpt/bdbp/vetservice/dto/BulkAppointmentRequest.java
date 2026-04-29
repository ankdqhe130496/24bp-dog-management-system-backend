package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class BulkAppointmentRequest {
    private List<String> dogCodes; // Danh sách 1000 chó
    private String reason;         // Tiêm phòng Dại
    private String doctorName;     // BS. Minh

    // --- THÊM CÁC THÔNG SỐ CHIA CA TỰ ĐỘNG ---
    private LocalDateTime startTime; // Bắt đầu lúc: 08:00 15/04/2026
    private int intervalMinutes;     // Khoảng cách mỗi đợt: 60 phút
    private int dogsPerSlot;         // Số lượng chó mỗi đợt: 50 con
}