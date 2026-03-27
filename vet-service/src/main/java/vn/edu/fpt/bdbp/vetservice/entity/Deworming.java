package vn.edu.fpt.bdbp.vetservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "24bp_dms_deworming")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Builder
public class Deworming {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "dog_code", nullable = false, length = 50)
    private String dogCode;

    // --- CÁC TRƯỜNG BỔ SUNG TỪ TÀI LIỆU Y KHOA ---

    @Column(name = "parasite_group", length = 50)
    private String parasiteGroup; // Phân loại: Nội ký sinh trùng (Giun, Sán) / Ngoại ký sinh trùng (Ghẻ, Ve) [cite: 138, 181]

    @Column(name = "parasite_type", length = 100)
    private String parasiteType; // Loại cụ thể: Giun đũa, Giun móc, Sán dây, Ghẻ Demodex, Ve... [cite: 151, 170, 181, 198, 218]

    @Column(name = "next_due_date")
    private LocalDate nextDueDate; // Lịch nhắc lại định kỳ hoặc uống đợt 2 theo phác đồ (VD: sau 7-10 ngày) [cite: 68, 71, 194]

    // --------------------------------------------

    @Column(name = "deworming_date", nullable = false)
    private LocalDate dewormingDate;

    @Column(name = "veterinarian", length = 100)
    private String veterinarian;

    @Column(name = "trainer", length = 100)
    private String trainer;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_code", referencedColumnName = "code", nullable = false)
    private Drug drug;

    @Column(name = "drug_code", insertable = false, updatable = false)
    private String drugCode;
}