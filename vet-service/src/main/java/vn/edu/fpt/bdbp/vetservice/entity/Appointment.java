package vn.edu.fpt.bdbp.vetservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "24bp_dms_appointment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Builder
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nối với Hồ sơ bệnh án của chú chó
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medical_record_id")
    private MedicalRecord medicalRecord;

    @Column(name = "appointment_time")
    private LocalDateTime appointmentTime;

    @Column(length = 500)
    private String reason; // Lý do khám (Tiêm phòng, nôn mửa...)

    @Column(name = "veterinarian_name")
    private String veterinarianName; // Bác sĩ được chỉ định

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private AppointmentStatus status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}