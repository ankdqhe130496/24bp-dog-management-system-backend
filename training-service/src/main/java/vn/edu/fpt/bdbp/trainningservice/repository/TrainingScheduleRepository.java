package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.TrainingSchedule;

import java.util.List;

@Repository
public interface TrainingScheduleRepository extends JpaRepository<TrainingSchedule, Long> {
    List<TrainingSchedule> findAllByIsActiveTrue();
    List<TrainingSchedule> findByScheduleNameContainingAndIsActiveTrueOrLocationContainingAndIsActiveTrue(String name, String loc);
    List<TrainingSchedule> findByTermSubjectIdAndIsActiveTrue(Long termSubjectId);
}
