package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingMeal;

import java.util.List;

public interface FeedingMealRepository extends JpaRepository<FeedingMeal, Long> {
    List<FeedingMeal> findByFeedingPlan_IdOrderByDisplayOrderAsc(Long feedingPlanId);

    boolean existsByFeedingPlan_IdAndMealTime(Long feedingPlanId, java.time.LocalTime mealTime);
}
