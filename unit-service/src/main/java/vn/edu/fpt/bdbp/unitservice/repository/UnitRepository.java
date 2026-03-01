package vn.edu.fpt.bdbp.unitservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.unitservice.entity.Unit;

import java.util.Optional;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 01/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 01/03/2026
 */
public interface UnitRepository extends JpaRepository<Unit, Integer> {

    Optional<Unit> findByUnitCode(String unitCode);

    boolean existsByUnitCode(String unitCode);
}