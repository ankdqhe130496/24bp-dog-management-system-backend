package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "24bp_dms_mark")
public class Mark {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "score_item_id")
    private Integer scoreItemId;

    @Column(name = "score")
    private Double score;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @Column(name = "is_active")
    private Boolean isActive = true;
}