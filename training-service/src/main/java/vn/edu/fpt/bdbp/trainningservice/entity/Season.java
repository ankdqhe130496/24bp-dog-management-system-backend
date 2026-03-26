package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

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
@Table(name = "24bp_dms_season")
public class Season {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalTime startTime;
    private LocalTime endTime;

    private int slotDuration;        // phút
    private int breakBetweenSlots;   // phút

    @OneToMany(mappedBy = "season", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SeasonBreak> breaks = new ArrayList<>();

    private boolean active;
}