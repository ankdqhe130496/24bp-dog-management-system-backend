package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "24bp_dms_major_subject_template")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class MajorSubjectTemplate {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "major_id")
    private Major major;

    @ManyToOne @JoinColumn(name = "subject_id")
    private Subject subject;

    private int weight;
}