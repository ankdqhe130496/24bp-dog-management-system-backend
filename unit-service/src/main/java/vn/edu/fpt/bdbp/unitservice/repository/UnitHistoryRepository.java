package vn.edu.fpt.bdbp.unitservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.unitservice.entity.UnitHistory;

import java.util.Date;
import java.util.List;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 02/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 02/03/2026
 */
@Repository
public interface UnitHistoryRepository extends JpaRepository<UnitHistory, Integer> {

    List<UnitHistory> findByUnitCode(String unitCode);

    List<UnitHistory> findByStartDateBetween(Date fromDate, Date toDate);
}