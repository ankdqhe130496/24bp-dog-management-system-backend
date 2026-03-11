package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.edu.fpt.bdbp.vetservice.entity.HealthStatus;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MedicalRecordResponse {

    private Integer id; // Khớp với Integer trong Entity
    private String code; // Mã hồ sơ (MR001)
    private String dogCode; // Mã chó để FE map thông tin từ Dog Service

    // Trạng thái sức khỏe hiện tại phục vụ hiển thị Badge màu sắc
    private HealthStatus currentHealthStatus;

    // Ngày khám gần nhất để hiển thị ở trang danh sách
    private LocalDate lastVisitDate;

    // Danh sách các lượt khám (Chỉ dùng khi xem chi tiết hồ sơ)
    private List<VisitResponse> visits;
}