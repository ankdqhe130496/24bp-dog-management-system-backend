package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.entity.Season;
import vn.edu.fpt.bdbp.trainningservice.entity.SeasonBreak;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.entity.TimetableEntry;
import vn.edu.fpt.bdbp.trainningservice.repository.SeasonRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.TimetableRepository;
import vn.edu.fpt.bdbp.trainningservice.service.TimetableService;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TimetableServiceImpl implements TimetableService {

    private final TimetableRepository timetableRepository;
    private final SeasonRepository seasonRepository;
    private final SemesterRepository semesterRepository;

    @Transactional
    public List<TimetableEntry> generateDay(Long semesterId, Long seasonId, LocalDate date) {

        Season season = seasonRepository.findById(seasonId)
                .orElseThrow(() -> new RuntimeException("Season not found"));

        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new RuntimeException("Semester not found"));

        List<TimetableEntry> result = new ArrayList<>();

        LocalTime current = season.getStartTime();
        int index = 1;
        while (current.isBefore(season.getEndTime())) {
            // ===== check break =====
            boolean inBreak = false;
            for (SeasonBreak b : season.getBreaks()) {
                if (!current.isBefore(b.getStartTime()) &&
                        current.isBefore(b.getEndTime())) {
                    current = b.getEndTime();
                    inBreak = true;
                    break;
                }
            }
            if (inBreak) continue;

            LocalTime end = current.plusMinutes(season.getSlotDuration());

            if (end.isAfter(season.getEndTime())) break;

            TimetableEntry entry = new TimetableEntry();
            entry.setDate(date);
            entry.setStartTime(current);
            entry.setEndTime(end);
            entry.setSlotIndex(index++);
            entry.setSemester(semester);
            entry.setSeason(season);

            result.add(entry);

            current = end.plusMinutes(season.getBreakBetweenSlots());
        }

        return timetableRepository.saveAll(result);
    }

    public List<TimetableEntry> getByDate(Long semesterId, LocalDate date) {
        return timetableRepository.findBySemesterIdAndDate(semesterId, date);
    }
}
