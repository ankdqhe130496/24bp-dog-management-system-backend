package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DewormingResponse {
    private Integer id;
    private String dogCode;

    // --- BỔ SUNG THEO TÀI LIỆU Y KHOA ---
    private String parasiteGroup; // Nội/Ngoại ký sinh trùng [cite: 139, 182]
    private String parasiteType;  // Giun đũa, Ghẻ, Ve... [cite: 139, 152, 182, 201]
    private LocalDate nextDueDate; // Ngày nhắc lại đợt tiếp theo [cite: 69, 71, 160, 195]

    private String drugCode;
    private String drugName;
    private LocalDate dewormingDate;
    private String veterinarian;
    private String trainer;
    private String note;
}