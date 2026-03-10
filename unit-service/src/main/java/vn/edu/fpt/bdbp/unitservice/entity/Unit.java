package vn.edu.fpt.bdbp.unitservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "24bp_dms_unit")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Unit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "unit_name")
    private String unitName;

    @Column(name = "unit_code", unique = true)
    private String unitCode;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Unit parent;
}