package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingPlan;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingStageCode;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface FeedingPlanRepository extends JpaRepository<FeedingPlan, Long> {
    List<FeedingPlan> findByStageCodeOrderByIdDesc(FeedingStageCode stageCode);

    @Query("SELECT p FROM FeedingPlan p WHERE p.stageCode = :stageCode AND p.active = true "
            + "AND p.effectiveFrom <= :atTime AND (p.effectiveTo IS NULL OR p.effectiveTo > :atTime) "
            + "ORDER BY p.effectiveFrom DESC")
    List<FeedingPlan> findActiveByStageAndTime(@Param("stageCode") FeedingStageCode stageCode,
                                               @Param("atTime") LocalDateTime atTime);

    @Query("SELECT p FROM FeedingPlan p WHERE p.id = :id")
    Optional<FeedingPlan> findByIdWithNoGraph(@Param("id") Long id);
}
