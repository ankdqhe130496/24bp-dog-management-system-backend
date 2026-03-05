package vn.edu.fpt.bdbp.unitservice.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Date;

@Entity
@Table(name = "24bp_dms_unit_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UnitHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "dog_code")
    private String dogCode;

    @Column(name = "unit_code")
    private String unitCode;

    @Column(name = "start_date")
    @Temporal(TemporalType.DATE)
    private Date startDate;

    @Column(name = "end_date")
    @Temporal(TemporalType.DATE)
    private Date endDate;

    @Column(name = "status")
    private int status;
}