package vn.edu.fpt.bdbp.vetservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "24bp_dms_vaccination")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vaccination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "dog_code", nullable = false, length = 50)
    private String dogCode;

    @Column(name = "vaccination_date", nullable = false)
    private LocalDate vaccinationDate;

    @Column(name = "veterinarian", length = 100)
    private String veterinarian;

    @Column(name = "trainer", length = 100)
    private String trainer;

    @Column(name = "note", columnDefinition = "TEXT") // Thêm trường note để ghi chú phản ứng sau tiêm
    private String note;

    @Column(name = "drug_code", insertable = false, updatable = false)
    private String drugCodeStr;

    // Quan hệ N-1 với Drug để lấy thông tin chi tiết loại Vaccine
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_code", referencedColumnName = "code", nullable = false)
    private Drug drug;
}