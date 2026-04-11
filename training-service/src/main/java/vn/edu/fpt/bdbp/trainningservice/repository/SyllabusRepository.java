package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.trainningservice.entity.Syllabus;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface SyllabusRepository extends JpaRepository<Syllabus, Long> {

    List<Syllabus> findBySubjectId(Long subjectId);

    List<Syllabus> findBySubjectIdAndActiveTrue(Long subjectId);

    boolean existsBySubjectIdAndVersion(Long subjectId, BigDecimal version);
}