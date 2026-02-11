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

    @Column(name = "veterinarian", nullable = false, length = 100)
    private String veterinarian;

    @Column(name = "trainer", nullable = false, length = 100)
    private String trainer;

    @Column(name = "drug_code", nullable = false, length = 50)
    private String drugCode;
}
