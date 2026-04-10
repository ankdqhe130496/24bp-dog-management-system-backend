package vn.edu.fpt.bdbp.dogservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingCostMode;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingStageCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "24dp_dms_feeding_plan", indexes = {
        @Index(name = "idx_feeding_plan_stage", columnList = "stage_code"),
        @Index(name = "idx_feeding_plan_active", columnList = "is_active,effective_from,effective_to")
})
public class FeedingPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "stage_code", nullable = false, length = 50)
    private FeedingStageCode stageCode;

    @Column(name = "plan_name", nullable = false, length = 200)
    private String planName;

    @Column(name = "daily_kcal_target", precision = 12, scale = 2)
    private BigDecimal dailyKcalTarget;

    @Column(name = "daily_cost_cap", precision = 18, scale = 2)
    private BigDecimal dailyCostCap;

    @Enumerated(EnumType.STRING)
    @Column(name = "cost_mode", nullable = false, length = 20)
    private FeedingCostMode costMode = FeedingCostMode.MANUAL;

    @Column(name = "decision_no", length = 100)
    private String decisionNo;

    @Column(name = "decision_note", length = 500)
    private String decisionNote;

    @Column(name = "effective_from", nullable = false)
    private LocalDateTime effectiveFrom;

    @Column(name = "effective_to")
    private LocalDateTime effectiveTo;

    @Column(name = "is_active", nullable = false)
    private boolean active;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "created_by", length = 50)
    private String createdBy;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "updated_by", length = 50)
    private String updatedBy;
}
