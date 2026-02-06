package vn.edu.fpt.bdbp.vetservice.entity;

import jakarta.persistence.*;
import lombok.*;
/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
@Entity
@Table(name = "24bp_dms_prescription_record")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "medical_record_code", nullable = false, length = 50)
    private String medicalRecordCode;

    @Column(name = "drug_code", nullable = false, length = 50)
    private String drugCode;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;
}
