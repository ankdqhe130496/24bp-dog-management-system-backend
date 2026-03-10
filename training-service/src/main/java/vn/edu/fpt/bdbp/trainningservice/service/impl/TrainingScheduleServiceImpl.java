package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.trainningservice.entity.TrainingSchedule;
import vn.edu.fpt.bdbp.trainningservice.repository.TrainingScheduleRepository;
import vn.edu.fpt.bdbp.trainningservice.service.TrainingScheduleService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainingScheduleServiceImpl implements TrainingScheduleService {
    private final TrainingScheduleRepository repository;

    @Override
    public TrainingSchedule create(TrainingSchedule schedule) {
        schedule.setIsActive(true);
        schedule.setStatus("UPCOMING");
        return repository.save(schedule);
    }

    @Override
    public TrainingSchedule getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Không thấy lịch thi!"));
    }

    @Override
    @Transactional
    public TrainingSchedule updateStatus(Long id, String status) {
        TrainingSchedule schedule = getById(id);
        schedule.setStatus(status);
        return repository.save(schedule);
    }

    @Override
    public List<TrainingSchedule> getAll() { return repository.findAll(); }

    @Override
    public void delete(Long id) {
        TrainingSchedule schedule = getById(id);
        schedule.setIsActive(false);
        repository.save(schedule);
    }

    @Override
    public TrainingSchedule update(Long id, TrainingSchedule schedule) {
        TrainingSchedule existing = getById(id);
        existing.setScheduleName(schedule.getScheduleName());
        existing.setExamDate(schedule.getExamDate());
        existing.setLocation(schedule.getLocation());
        return repository.save(existing);
    }

    @Override
    public List<TrainingSchedule> getByTermSubject(Long termSubjectId) {
        return repository.findByTermSubjectId(termSubjectId);
    }
}