package vn.edu.fpt.bdbp.dogservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "24dp_dms_feeding_level")
public class FeedingLevel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name_feeding_level", nullable = false)
    private String nameFeedingLevel;

    @Column(name = "cost", precision = 18, scale = 2)
    private BigDecimal cost;
}
