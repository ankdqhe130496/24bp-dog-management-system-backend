package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.ComponentWeight;

import java.util.List;
/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
@Repository
public interface ComponentWeightRepository extends JpaRepository<ComponentWeight, Long> {
    List<ComponentWeight> findBySemester_Id(Long semesterId);
}