package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "24bp_dms_class",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"semester_id", "major_id", "class_code"}
        ))
public class ClassEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "class_code", nullable = false, length = 50)
    private String classCode;

    private String name;

    @ManyToOne
    @JoinColumn(name = "semester_id", nullable = false)
    private Semester semester;

    @ManyToOne
    @JoinColumn(name = "major_id")
    private Major major;

    private Integer maxStudents = 50;
    private Integer currentStudents = 0;

    @Column(name = "start_date")
    private LocalDateTime startDate;

    @Column(name = "end_date")
    private LocalDateTime endDate;

    private String teacherName;

    private Boolean active = true;

    @Column(name = "create_by")
    private String createBy;
    @Column(name = "create_at")
    private LocalDateTime createAt;
    @Column(name = "update_by")
    private String updateBy;
    @Column(name = "update_at")
    private LocalDateTime updateAt;

    @ElementCollection
    @CollectionTable(
            name = "24bp_dms_class_student",
            joinColumns = @JoinColumn(name = "class_id")
    )
    @Column(name = "dog_code", length = 50)
    private List<String> dogCodes = new ArrayList<>();

    @ManyToMany(mappedBy = "classes")
    private List<TimetableEntry> timetableEntries = new ArrayList<>();

    public void addDogCode(String dogCode) {
        if (!this.dogCodes.contains(dogCode)) {
            this.dogCodes.add(dogCode);
            this.currentStudents = this.dogCodes.size();
        }
    }

    public void removeDogCode(String dogCode) {
        this.dogCodes.remove(dogCode);
        this.currentStudents = this.dogCodes.size();
    }
}