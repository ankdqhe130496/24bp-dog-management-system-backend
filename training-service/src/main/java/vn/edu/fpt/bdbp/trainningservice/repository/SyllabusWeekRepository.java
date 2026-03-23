package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusWeek;

import java.util.List;

public interface SyllabusWeekRepository extends JpaRepository<SyllabusWeek, Long> {

    List<SyllabusWeek> findBySyllabusIdOrderByWeekNumber(Long syllabusId);

}