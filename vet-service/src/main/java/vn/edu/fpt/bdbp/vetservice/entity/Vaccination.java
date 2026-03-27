package vn.edu.fpt.bdbp.vetservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "24bp_dms_vaccination")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Builder
public class Vaccination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "dog_code", nullable = false, length = 50)
    private String dogCode;

    @Column(name = "vaccination_date", nullable = false)
    private LocalDate vaccinationDate;

    // --- CÁC TRƯỜNG BỔ SUNG TỪ TÀI LIỆU Y KHOA ---

    @Column(name = "target_disease", length = 100)
    private String targetDisease; // Bệnh phòng ngừa (Dại, Care, Parvo, Viêm gan...) [cite: 18, 452, 472]

    @Column(name = "next_due_date")
    private LocalDate nextDueDate; // Lịch tiêm nhắc lại hàng năm theo định kỳ [cite: 18, 490, 507]

    // --------------------------------------------

    @Column(name = "veterinarian", length = 100)
    private String veterinarian;

    @Column(name = "trainer", length = 100)
    private String trainer;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "drug_code", insertable = false, updatable = false)
    private String drugCodeStr;

    // Quan hệ N-1 với Drug để lấy thông tin chi tiết loại Vaccine
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_code", referencedColumnName = "code", nullable = false)
    private Drug drug;
}