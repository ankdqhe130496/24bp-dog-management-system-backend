package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisitResponse {

    private Integer id;

    private Integer medicalRecordId;

    private LocalDate visitDate;
    private LocalDate nextDueDate;
    private String veterinarianName;

    private String diseaseName;
    private String category;

    private String symptoms;

    private String note;

    // --- BỔ SUNG THEO TÀI LIỆU Y KHOA ---

    // Ghi chép các thủ thuật như: Khâu vết thương, nắn khớp, nẹp xương... [cite: 250, 271, 280]
    private String surgicalProcedure;

    // ID liên kết tới từ điển bệnh để FE có thể tra cứu nhanh nguyên nhân/phòng bệnh [cite: 5, 13]
    private Integer diseaseDictionaryId;

    // ------------------------------------

    private LocalDateTime createdAt;

    // Danh sách thuốc kê trong lần khám này kèm theo liều lượng, cách dùng chi tiết [cite: 21, 24, 37]
    private List<PrescriptionRecordResponse> prescriptions;
}