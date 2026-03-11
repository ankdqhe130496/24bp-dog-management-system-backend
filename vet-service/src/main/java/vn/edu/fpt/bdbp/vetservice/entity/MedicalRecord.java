package vn.edu.fpt.bdbp.vetservice.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "24bp_dms_medical_record")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MedicalRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String code;

    @Column(name = "dog_code")
    private String dogCode;

    @Column(name = "current_health_status")
    private String currentHealthStatus;

    @Column(name = "last_visit_date")
    private LocalDate lastVisitDate;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "medicalRecord", cascade = CascadeType.ALL)
    private List<Visit> visits; // Hibernate sẽ tự lôi danh sách Visit ra đây
}