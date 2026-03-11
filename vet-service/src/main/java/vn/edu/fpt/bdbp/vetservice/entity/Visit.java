package vn.edu.fpt.bdbp.vetservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "24bp_dms_visit")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Visit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "visit_date", nullable = false)
    private LocalDate visitDate;

    @Column(name = "veterinarian", nullable = false, length = 100)
    private String veterinarian;

    @Column(name = "disease_name", length = 200)
    private String diseaseName;

    @Column(name = "symptoms", columnDefinition = "TEXT")
    private String symptoms;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medical_record_id")
    @JsonIgnore // <--- LÁ BÙA QUAN TRỌNG NHẤT: Cắt đứt vòng lặp JSON
    private MedicalRecord medicalRecord;
}