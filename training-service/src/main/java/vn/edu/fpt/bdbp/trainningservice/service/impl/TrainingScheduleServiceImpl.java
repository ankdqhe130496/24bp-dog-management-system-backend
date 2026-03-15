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
        if (schedule.getStatus() == null) {
            schedule.setStatus("UPCOMING");
        }
        return repository.save(schedule);
    }

    @Override
    public List<TrainingSchedule> getAll(String keyword) {

        if (keyword != null && !keyword.trim().isEmpty()) {
            return repository.findByScheduleNameContainingAndIsActiveTrueOrLocationContainingAndIsActiveTrue(keyword, keyword);
        }
        return repository.findAllByIsActiveTrue();
    }

    @Override
    public TrainingSchedule getById(Long id) {
        return repository.findById(id)
                .filter(TrainingSchedule::getIsActive)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lịch huấn luyện hoặc đã bị xóa!"));
    }

    @Override
    @Transactional
    public TrainingSchedule update(Long id, TrainingSchedule scheduleRequest) {
        TrainingSchedule existing = getById(id);

        existing.setScheduleName(scheduleRequest.getScheduleName());
        existing.setExamDate(scheduleRequest.getExamDate());
        existing.setLocation(scheduleRequest.getLocation());


        if (scheduleRequest.getStatus() != null) {
            existing.setStatus(scheduleRequest.getStatus());
        }

        return repository.save(existing);
    }
    @Override
    public void delete(Long id) {
        TrainingSchedule schedule = getById(id);
        schedule.setIsActive(false);
        repository.save(schedule);
    }

    @Override
    public List<TrainingSchedule> getByTermSubject(Long termSubjectId) {
        return repository.findByTermSubjectIdAndIsActiveTrue(termSubjectId);
    }
}