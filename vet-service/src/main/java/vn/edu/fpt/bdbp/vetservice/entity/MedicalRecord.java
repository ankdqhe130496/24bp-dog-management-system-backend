package vn.edu.fpt.bdbp.vetservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "24bp_dms_medical_record")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    @Column(name = "dog_code", nullable = false, length = 50)
    private String dogCode;

    // Trạng thái sức khỏe hiện tại phục vụ hiển thị Badge ở FE
    @Enumerated(EnumType.STRING)
    @Column(name = "current_health_status")
    private HealthStatus currentHealthStatus;

    // Ngày khám gần nhất để hiển thị ở trang Cases
    @Column(name = "last_visit_date")
    private LocalDate lastVisitDate;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Quan hệ 1-N với các lần khám (Visits)
    @OneToMany(mappedBy = "medicalRecord", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @OrderBy("visitDate DESC") // Sắp xếp lần khám mới nhất lên đầu
    private List<Visit> visits;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        if (this.currentHealthStatus == null) {
            this.currentHealthStatus = HealthStatus.KHỎE_MẠNH;
        }
    }
}