package vn.edu.fpt.bdbp.dogservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "24dp_dms_dog_weight")
public class DogWeight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "dog_code", referencedColumnName = "dog_code")
    private Dog dog;

    @Column(name = "weight_date")
    private LocalDate weightDate;

    @Column(name = "weight", precision = 10, scale = 2)
    private BigDecimal weight;
}
