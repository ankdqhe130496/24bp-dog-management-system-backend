package vn.edu.fpt.bdbp.unitservice.service;

import vn.edu.fpt.bdbp.unitservice.entity.UnitHistory;

import java.util.Date;
import java.util.List;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 02/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 02/03/2026
 */
public interface UnitHistoryService {
    UnitHistory create(UnitHistory unitHistory);

    UnitHistory update(Integer id, UnitHistory unitHistory);

    void delete(Integer id);

    UnitHistory getById(Integer id);

    List<UnitHistory> getAll();

    List<UnitHistory> getByUnitCode(String unitCode);

    List<UnitHistory> filterByDate(Date fromDate, Date toDate);
}
