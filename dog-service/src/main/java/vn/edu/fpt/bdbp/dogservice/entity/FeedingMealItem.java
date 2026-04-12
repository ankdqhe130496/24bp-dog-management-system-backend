package vn.edu.fpt.bdbp.dogservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "24dp_dms_feeding_meal_item", indexes = {
        @Index(name = "idx_feeding_item_meal", columnList = "feeding_meal_id")
})
public class FeedingMealItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "feeding_meal_id", nullable = false)
    private FeedingMeal feedingMeal;

    @Column(name = "item_name", nullable = false, length = 200)
    private String itemName;

    @Column(name = "weight_g", precision = 12, scale = 2)
    private BigDecimal weightG;

    @Column(name = "protein_g", precision = 12, scale = 2)
    private BigDecimal proteinG;

    @Column(name = "fat_g", precision = 12, scale = 2)
    private BigDecimal fatG;

    @Column(name = "carb_g", precision = 12, scale = 2)
    private BigDecimal carbG;

    @Column(name = "fiber_g", precision = 12, scale = 2)
    private BigDecimal fiberG;

    @Column(name = "note", length = 500)
    private String note;
}
