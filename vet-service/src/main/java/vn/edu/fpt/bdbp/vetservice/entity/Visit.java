package vn.edu.fpt.bdbp.vetservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "24bp_dms_visit")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Builder // Thêm Builder để dễ dàng tạo object trong Service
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

    // --- CÁC TRƯỜNG BỔ SUNG TỪ TÀI LIỆU Y KHOA ---

    @Column(name = "surgical_procedure", columnDefinition = "TEXT")
    private String surgicalProcedure; // Ghi chép thủ thuật ngoại khoa (Khâu vết thương, Nẹp xương, Nắn khớp...)

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "disease_dictionary_id")
    private DiseaseDictionary diseaseDictionary; // Liên kết tới từ điển bệnh để tra cứu phác đồ

    // --------------------------------------------
    @Column(name = "next_due_date")
    private LocalDate nextDueDate;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medical_record_id")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private MedicalRecord medicalRecord;

    @OneToMany(mappedBy = "visit", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PrescriptionRecord> prescriptions;
}