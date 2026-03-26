package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;
import lombok.*;
import vn.edu.fpt.bdbp.trainningservice.util.GradeStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * CREATE BY: Hoclhhe176114
 * CREATE DATE:06/02/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "24bp_dms_grade")
public class Grade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "dog_id")
    private Long dogId;
    @Column(name = "dog_code")
    private String dogCode;
    @Column(name = "dog_name")
    private String dogName;

    @ManyToOne
    @JoinColumn(name = "semester_id")
    private Semester semester;

    @ManyToOne
    @JoinColumn(name = "major_id")
    private Major major;

    @OneToMany(mappedBy = "grade", cascade = CascadeType.ALL)
    private List<GradeDetail> details;

    public void addDetail(GradeDetail detail) {
        this.details.add(detail);
        detail.setGrade(this);
    }

    public void removeDetail(GradeDetail detail) {
        details.remove(detail);
        detail.setGrade(null);
    }

    private double average = 0;

    private int status = 0;

    @Column(name = "create_by")
    private String createBy;

    @Column(name = "create_at")
    private LocalDateTime createAt;

    @Column(name = "confirm_by")
    private String confirmBy;

    @Column(name = "confirm_at")
    private LocalDateTime confirmAt;

    @Column(name = "approve_by")
    private String approveBy;

    @Column(name = "approve_at")
    private LocalDateTime approveAt;

    public GradeStatus getStatusEnum() {
        return GradeStatus.fromValue(this.status);
    }

    public void setStatusEnum(GradeStatus status) {
        this.status = status.getValue();
    }

}