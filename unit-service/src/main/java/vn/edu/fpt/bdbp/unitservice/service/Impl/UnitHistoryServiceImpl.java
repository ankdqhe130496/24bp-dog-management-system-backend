package vn.edu.fpt.bdbp.unitservice.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.unitservice.entity.UnitHistory;
import vn.edu.fpt.bdbp.unitservice.repository.UnitHistoryRepository;
import vn.edu.fpt.bdbp.unitservice.service.UnitHistoryService;

import java.util.Date;
import java.util.List;

/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 02/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 02/03/2026
 */

@Service
@RequiredArgsConstructor
public class UnitHistoryServiceImpl implements UnitHistoryService {

    private final UnitHistoryRepository repository;

    @Override
    public UnitHistory create(UnitHistory unitHistory) {
        return repository.save(unitHistory);
    }

    @Override
    public UnitHistory update(Integer id, UnitHistory unitHistory) {
        UnitHistory existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("UnitHistory not found"));

        existing.setDogCode(unitHistory.getDogCode());
        existing.setUnitCode(unitHistory.getUnitCode());
        existing.setStartDate(unitHistory.getStartDate());
        existing.setEndDate(unitHistory.getEndDate());
        existing.setStatus(unitHistory.getStatus());

        return repository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public UnitHistory getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("UnitHistory not found"));
    }

    @Override
    public List<UnitHistory> getAll() {
        return repository.findAll();
    }

    @Override
    public List<UnitHistory> getByUnitCode(String unitCode) {
        return repository.findByUnitCode(unitCode);
    }

    @Override
    public List<UnitHistory> filterByDate(Date fromDate, Date toDate) {
        return repository.findByStartDateBetween(fromDate, toDate);
    }
}