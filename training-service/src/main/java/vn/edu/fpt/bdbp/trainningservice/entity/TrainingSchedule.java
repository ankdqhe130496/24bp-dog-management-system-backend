    package vn.edu.fpt.bdbp.trainningservice.entity;

    import jakarta.persistence.*;
    import lombok.*;
    import java.time.LocalDateTime;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Entity
    @Table(name = "24bp_dms_training_schedule")
    public class TrainingSchedule {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "schedule_name")
        private String scheduleName;

        @Column(name = "exam_date")
        private LocalDateTime examDate;

        @Column(name = "location")
        private String location;

        @ManyToOne
        @JoinColumn(name = "term_subject_id")
        private TermSubject termSubject;

        @ManyToOne
        @JoinColumn(name = "mark_type_id")
        private MarkType markType;

        @Column(name = "status")
        private String status;

        @Column(name = "is_active")
        private Boolean isActive;
    }