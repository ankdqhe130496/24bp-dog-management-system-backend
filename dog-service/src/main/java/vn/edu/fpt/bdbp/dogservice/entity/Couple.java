package vn.edu.fpt.bdbp.dogservice.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.converter.CoupleStatusDbConverter;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="24dp_dms_couple")
public class Couple {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "dad_dog_code")
    private String dadDogCode;

    @Column(name = "mom_dog_code")
    private String momDogCode;

    @Column(name = "mating_date")
    private LocalDate matingDate;

    @Column(name = "status")
    @Convert(converter = CoupleStatusDbConverter.class)
    private CoupleStatus status;
}
