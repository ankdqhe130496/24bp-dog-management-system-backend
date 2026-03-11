package vn.edu.fpt.bdbp.vetservice.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "24bp_dms_visit")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Visit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medical_record_id", nullable = false)
    @JsonBackReference // Giúp tránh lỗi vòng lặp khi trả về JSON


    @Column(name = "visit_date", nullable = false)
    private LocalDate visitDate;

    @Column(name = "veterinarian", nullable = false, length = 100)
    private String veterinarian;

    @Column(name = "disease_name", length = 255)
    private String diseaseName;

    @Column(name = "symptoms", columnDefinition = "TEXT")
    private String symptoms;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "visit", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PrescriptionRecord> prescriptions;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medical_record_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties("visits") // Chặn không cho in ngược lại list visits từ MedicalRecord
    private MedicalRecord medicalRecord;
}