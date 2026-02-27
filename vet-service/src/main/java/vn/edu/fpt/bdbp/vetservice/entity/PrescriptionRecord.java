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


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "visit_id", nullable = false)
    private Visit visit;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_code", referencedColumnName = "code", nullable = false)
    private Drug drug;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;
}
