package vn.edu.fpt.bdbp.vetservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "24bp_dms_deworming")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Deworming {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "dog_code", nullable = false, length = 50)
    private String dogCode;

    @Column(name = "parasite_type", nullable = false, length = 100)
    private String parasiteType;

    @Column(name = "drug_code", nullable = false, length = 50)
    private String drugCode;

    @Column(name = "deworming_date", nullable = false)
    private LocalDate dewormingDate;

    @Column(name = "veterinarian", nullable = false, length = 100)
    private String veterinarian;

    @Column(name = "trainer", nullable = false, length = 100)
    private String trainer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_code", referencedColumnName = "code", nullable = false)
    private Drug drug;
}
