package vn.edu.fpt.bdbp.unitservice.service;

import vn.edu.fpt.bdbp.unitservice.entity.Unit;

import java.util.List;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 01/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 01/03/2026
 */
public interface UnitService {
    List<Unit> getAll();

    Unit getById(Integer id);

    Unit create(Unit unit);

    void delete(Integer id);
}
