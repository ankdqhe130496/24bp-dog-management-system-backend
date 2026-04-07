package vn.edu.fpt.bdbp.dogservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "24dp_dms_criteria")
public class Criteria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "criteria_name", nullable = false)
    private String criteriaName;

    @Column(name = "description")
    private String description;

    /** Điểm tối đa cho tiêu chí này (điểm nhập cho chó phải trong [0, maxScore]). */
    @Column(name = "max_score", nullable = false)
    private Integer maxScore;
}

