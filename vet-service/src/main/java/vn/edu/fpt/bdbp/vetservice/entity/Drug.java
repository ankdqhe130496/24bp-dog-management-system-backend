package vn.edu.fpt.bdbp.vetservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "drug")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Drug {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "drug_code", nullable = false, unique = true)
    private String drugCode;

    @Column(name = "drug_name", nullable = false)
    private String drugName;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;
}
