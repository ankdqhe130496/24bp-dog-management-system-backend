package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "24bp_dms_mark_item")
public class MarkItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "grade_report_id")
    private Integer gradeReportId;

    @Column(name = "mark_type_id")
    private Integer scoreTypeId;

    @Column(name = "weight")
    private Integer weight;
}