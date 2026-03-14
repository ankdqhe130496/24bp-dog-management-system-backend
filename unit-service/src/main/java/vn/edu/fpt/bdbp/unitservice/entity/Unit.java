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

    @Column(name = "name")
    private String name;

    @Column(name = "code", unique = true)
    private String code;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Unit parent;
}