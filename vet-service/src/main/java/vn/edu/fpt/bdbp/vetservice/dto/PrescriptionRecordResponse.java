package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionRecordResponse {
    private Integer id;
    private String drugCode;
    private String drugName;
    private String unit;
    private Integer quantity;

    // --- BỔ SUNG THEO TÀI LIỆU Y KHOA ---
    private String dosage;      // Liều lượng (VD: 50mg/kg) [cite: 24, 37, 51, 55]
    private String usageRoute;  // Đường dùng (Uống, Tiêm bắp, Bôi...) [cite: 24, 34, 51, 111]
    private String frequency;   // Tần suất (VD: 2 lần/ngày) [cite: 24, 68, 71, 94]
}