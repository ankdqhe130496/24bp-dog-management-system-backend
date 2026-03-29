package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusComponent;

import java.util.List;

public interface SyllabusComponentRepository extends JpaRepository<SyllabusComponent, Long> {

    List<SyllabusComponent> findBySyllabusId(Long syllabusId);
    List<SyllabusComponent> findBySyllabusIdAndParentIsNull(Long syllabusId);
}