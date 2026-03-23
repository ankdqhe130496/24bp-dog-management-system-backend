package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
@Entity
@Table(name = "24bp_dms_semester_subject",
        uniqueConstraints = @UniqueConstraint(columnNames = {
                "semester_id", "subject_id", "major_id"
        }))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SemesterSubject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "semester_id")
    private Semester semester;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;

    @ManyToOne
    @JoinColumn(name = "syllabus_id")
    private Syllabus syllabus;

    @ManyToOne
    @JoinColumn(name = "major_id")
    private Major major; // null = môn chung

    private int weight;
}