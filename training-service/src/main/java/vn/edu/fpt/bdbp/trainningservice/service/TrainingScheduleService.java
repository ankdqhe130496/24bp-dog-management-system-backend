package vn.edu.fpt.bdbp.trainningservice.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.edu.fpt.bdbp.trainningservice.dto.TrainingScheduleDTO;
import vn.edu.fpt.bdbp.trainningservice.entity.TrainingSchedule;
import java.util.List;

public interface TrainingScheduleService {
    TrainingSchedule create(TrainingSchedule schedule);
    List<TrainingSchedule> getAll();
    TrainingSchedule getById(Long id);
    TrainingSchedule update(Long id, TrainingSchedule schedule);
    void delete(Long id);
    List<TrainingSchedule> getByTermSubject(Long termSubjectId);
    TrainingSchedule updateStatus(Long id, String status);
}
