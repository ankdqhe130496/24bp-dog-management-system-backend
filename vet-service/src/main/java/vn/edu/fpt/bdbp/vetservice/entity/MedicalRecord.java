package vn.edu.fpt.bdbp.vetservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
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
    private List<Visit> visits;

    @OneToMany(mappedBy = "medicalRecord", cascade = CascadeType.ALL)
    @JsonIgnore // Ngăn Jackson lặp: Appointment -> MedicalRecord -> Appointments...
    private List<Appointment> appointments;
}