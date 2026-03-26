package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.entity.TimetableEntry;

import java.time.LocalDate;
import java.util.List;

public interface TimetableService {
    List<TimetableEntry> generateDay(Long semesterId, Long seasonId, LocalDate date);
    List<TimetableEntry> getByDate(Long semesterId, LocalDate date);
}
