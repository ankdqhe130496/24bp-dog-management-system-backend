package vn.edu.fpt.bdbp.dogservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingAssignmentScopeType;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "24dp_dms_feeding_plan_assignment", indexes = {
        @Index(name = "idx_feeding_assign_scope", columnList = "scope_type,dog_code,dog_status_id,is_active"),
        @Index(name = "idx_feeding_assign_plan", columnList = "feeding_plan_id")
})
public class FeedingPlanAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "scope_type", nullable = false, length = 20)
    private FeedingAssignmentScopeType scopeType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dog_status_id")
    private DogStatus dogStatus;

    /** Khi scope = DOG: mã chó áp dụng riêng. */
    @Column(name = "dog_code", length = 50)
    private String dogCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "feeding_plan_id", nullable = false)
    private FeedingPlan feedingPlan;

    @Column(name = "effective_from", nullable = false)
    private LocalDateTime effectiveFrom;

    @Column(name = "effective_to")
    private LocalDateTime effectiveTo;

    @Column(name = "is_active", nullable = false)
    private boolean active;
}
