package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "24bp_dms_grade_report")
public class GradeReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "so_hieu")
    private String soHieu;

    @Column(name = "term_subject_id")
    private Integer termSubjectId;

    @Column(name = "final_score")
    private Float finalScore;
}