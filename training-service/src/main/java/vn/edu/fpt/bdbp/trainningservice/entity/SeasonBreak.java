package vn.edu.fpt.bdbp.trainningservice.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:27/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 27/03/2026
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "24bp_dms_season_break")
public class SeasonBreak {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalTime startTime;
    private LocalTime endTime;

    private String name;

    @ManyToOne
    @JoinColumn(name = "season_id")
    private Season season;
}