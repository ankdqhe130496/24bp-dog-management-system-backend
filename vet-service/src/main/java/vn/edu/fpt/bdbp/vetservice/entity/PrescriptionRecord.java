package vn.edu.fpt.bdbp.vetservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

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

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    // Quan hệ N-1 với Visit
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "visit_id", nullable = false)
    @JsonIgnore
    private Visit visit;

    // Quan hệ N-1 với Drug thông qua cột 'code' của bảng Drug
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_code", referencedColumnName = "code", nullable = false)
    private Drug drug;

    // Bổ sung trường này để lấy drugCode nhanh khi cần mà không cần join toàn bộ Object Drug
    @Column(name = "drug_code", insertable = false, updatable = false)
    private String drugCode;
}