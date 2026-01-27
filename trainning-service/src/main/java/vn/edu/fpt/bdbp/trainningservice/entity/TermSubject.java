package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "term_subject")
public class TermSubject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "subject_id")
    private Integer subjectId;

    @Column(name = "term_code")
    private Integer termCode;

    @Column(name = "weight")
    private Integer weight;
}