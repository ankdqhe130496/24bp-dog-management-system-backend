package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.edu.fpt.bdbp.vetservice.entity.HealthStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MedicalRecordResponse {
    private Integer id;
    private String code;
    private String dogCode;
    private LocalDateTime createdAt;
    private HealthStatus currentHealthStatus;
    private LocalDate lastVisitDate;

    // Thống kê nhanh để FE hiển thị compact card
    private String lastVaccinationName;
    private LocalDate lastVaccinationDate;
    private Integer totalVisits;

    private List<VisitResponse> visits;
}