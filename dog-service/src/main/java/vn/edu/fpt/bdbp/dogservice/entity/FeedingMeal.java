package vn.edu.fpt.bdbp.dogservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "24dp_dms_feeding_meal", uniqueConstraints = {
        @UniqueConstraint(name = "uk_feeding_meal_plan_order", columnNames = {"feeding_plan_id", "display_order"})
}, indexes = {
        @Index(name = "idx_feeding_meal_plan", columnList = "feeding_plan_id")
})
public class FeedingMeal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "feeding_plan_id", nullable = false)
    private FeedingPlan feedingPlan;

    @Column(name = "meal_name", nullable = false, length = 100)
    private String mealName;

    @Column(name = "meal_time")
    private LocalTime mealTime;

    @Column(name = "display_order", nullable = false)
    private Integer displayOrder;
}
