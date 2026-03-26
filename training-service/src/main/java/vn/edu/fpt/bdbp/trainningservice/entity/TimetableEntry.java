package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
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
@Table(name = "24bp_dms_timetable_entry")
public class TimetableEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    private LocalTime startTime;
    private LocalTime endTime;

    @Column(name="slot_index")
    private int slotIndex;

    private String subjectName;
    private String teacher;
    private String location;
    private String note;

    @ManyToOne
    private Semester semester;

    @ManyToOne
    private Season season;

    @ManyToOne
    private Slot syllabusSlot;
}