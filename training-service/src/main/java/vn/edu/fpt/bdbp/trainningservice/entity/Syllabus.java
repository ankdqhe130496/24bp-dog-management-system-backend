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
@Table(name = "24bp_dms_syllabus")
public class Syllabus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title; // tên đề cương
    @Column(columnDefinition = "TEXT")
    private String description; // mô tả môn
    private String objectives; // mục tiêu học
    private String assessment; // mô tả cách đánh giá (text)
    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;
    private Integer version; // version đề cương
    private Boolean active;
    @Column(name="create_by")
    private String createBy;
    @Column(name="create_at")
    private LocalDateTime createAt;
    @Column(name="update_by")
    private String updateBy;
    @Column(name="update_at")
    private LocalDateTime updateAt;
    // components (midterm, final,...)
    @OneToMany(mappedBy = "syllabus", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SyllabusComponent> syllabusComponents;

    @OneToMany(mappedBy = "syllabus", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SyllabusWeek> syllabusWeeks;
}