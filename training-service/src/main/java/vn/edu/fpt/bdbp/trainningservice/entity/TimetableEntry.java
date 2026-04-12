package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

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
    private Slot syllabusSlot;

    @ManyToMany
    @JoinTable(
            name = "24bp_dms_timetable_class",
            joinColumns = @JoinColumn(name = "timetable_id"),
            inverseJoinColumns = @JoinColumn(name = "class_id")
    )
    private List<ClassEntity> classes = new ArrayList<>();

    // Helper methods
    public void addClass(ClassEntity clazz) {
        if (!this.classes.contains(clazz)) {
            this.classes.add(clazz);
        }
    }

    public void removeClass(ClassEntity clazz) {
        this.classes.remove(clazz);
    }

}