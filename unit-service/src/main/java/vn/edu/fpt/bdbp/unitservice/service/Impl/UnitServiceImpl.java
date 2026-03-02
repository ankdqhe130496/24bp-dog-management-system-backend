package vn.edu.fpt.bdbp.unitservice.service.Impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.unitservice.entity.Unit;
import vn.edu.fpt.bdbp.unitservice.repository.UnitRepository;
import vn.edu.fpt.bdbp.unitservice.service.UnitService;

import java.util.List;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 01/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 01/03/2026
 */
@Service
public class UnitServiceImpl implements UnitService {

    private final UnitRepository unitRepository;

    public UnitServiceImpl(UnitRepository unitRepository) {
        this.unitRepository = unitRepository;
    }

    @Override
    public List<Unit> getAll() {
        return unitRepository.findAll();
    }

    @Override
    public Unit getById(Integer id) {
        return unitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Unit not found"));
    }

    @Override
    public Unit create(Unit unit) {
        if (unitRepository.existsByUnitCode(unit.getUnitCode())) {
            throw new RuntimeException("Unit code already exists");
        }
        return unitRepository.save(unit);
    }

    @Override
    public void delete(Integer id) {
        unitRepository.deleteById(id);
    }
}