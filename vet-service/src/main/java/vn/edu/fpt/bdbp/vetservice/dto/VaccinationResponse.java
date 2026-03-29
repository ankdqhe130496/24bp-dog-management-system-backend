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
public class VaccinationResponse {
    private Integer id;
    private String dogCode;

    // --- BỔ SUNG THEO TÀI LIỆU Y KHOA ---
    private String targetDisease; // Bệnh phòng ngừa (Dại, Care...) [cite: 107, 440, 453, 481, 497, 522]
    private LocalDate nextDueDate; // Lịch tiêm nhắc lại hàng năm [cite: 472, 490, 507, 535]

    private LocalDate vaccinationDate;
    private String veterinarian;
    private String trainer;
    private String drugCode;
    private String drugName;
    private String note;
}