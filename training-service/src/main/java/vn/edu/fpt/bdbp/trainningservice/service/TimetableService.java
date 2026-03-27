package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.dto.TimetableRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.TimetableEntry;

import java.time.LocalDate;
import java.util.List;

public interface TimetableService {

    List<TimetableEntry> getBySemester(Long semesterId);

    TimetableEntry create(Long semesterId, TimetableRequest req);

    TimetableEntry update(Long id, TimetableRequest req);

    void delete(Long id);
}
