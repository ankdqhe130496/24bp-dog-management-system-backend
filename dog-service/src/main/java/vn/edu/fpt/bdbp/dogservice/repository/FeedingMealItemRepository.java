package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingMealItem;

import java.util.List;

public interface FeedingMealItemRepository extends JpaRepository<FeedingMealItem, Long> {
    List<FeedingMealItem> findByFeedingMeal_IdOrderByIdAsc(Long feedingMealId);

    List<FeedingMealItem> findByFeedingMeal_FeedingPlan_Id(Long feedingPlanId);
}
