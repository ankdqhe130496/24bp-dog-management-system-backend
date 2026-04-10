package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingPlanAssignment;
import vn.edu.fpt.bdbp.dogservice.util.enums.FeedingAssignmentScopeType;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface FeedingPlanAssignmentRepository extends JpaRepository<FeedingPlanAssignment, Long> {
    @Query("SELECT a FROM FeedingPlanAssignment a "
            + "LEFT JOIN FETCH a.feedingPlan p "
            + "WHERE a.scopeType = :scopeType AND a.dogCode = :dogCode AND a.active = true "
            + "AND a.effectiveFrom <= :atTime AND (a.effectiveTo IS NULL OR a.effectiveTo > :atTime) "
            + "ORDER BY a.effectiveFrom DESC")
    List<FeedingPlanAssignment> findActiveDogAssignments(@Param("scopeType") FeedingAssignmentScopeType scopeType,
                                                         @Param("dogCode") String dogCode,
                                                         @Param("atTime") LocalDateTime atTime);

    @Query("SELECT a FROM FeedingPlanAssignment a "
            + "LEFT JOIN FETCH a.feedingPlan p "
            + "LEFT JOIN FETCH a.dogStatus s "
            + "WHERE a.scopeType = :scopeType AND s.id = :statusId AND a.active = true "
            + "AND a.effectiveFrom <= :atTime AND (a.effectiveTo IS NULL OR a.effectiveTo > :atTime) "
            + "ORDER BY a.effectiveFrom DESC")
    List<FeedingPlanAssignment> findActiveStatusAssignments(@Param("scopeType") FeedingAssignmentScopeType scopeType,
                                                            @Param("statusId") Long statusId,
                                                            @Param("atTime") LocalDateTime atTime);

    @Query("SELECT a FROM FeedingPlanAssignment a WHERE a.scopeType = :scopeType AND a.dogStatus.id = :statusId AND a.active = true")
    List<FeedingPlanAssignment> findActiveByStatusId(@Param("scopeType") FeedingAssignmentScopeType scopeType,
                                                     @Param("statusId") Long statusId);

    @Query("SELECT a FROM FeedingPlanAssignment a WHERE a.scopeType = :scopeType AND a.dogCode = :dogCode AND a.active = true")
    List<FeedingPlanAssignment> findActiveByDogCode(@Param("scopeType") FeedingAssignmentScopeType scopeType,
                                                    @Param("dogCode") String dogCode);

    @Query("SELECT a FROM FeedingPlanAssignment a LEFT JOIN FETCH a.feedingPlan p LEFT JOIN FETCH a.dogStatus s WHERE a.id = :id")
    Optional<FeedingPlanAssignment> findByIdWithRefs(@Param("id") Long id);
}
