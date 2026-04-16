package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.edu.fpt.bdbp.trainningservice.entity.Syllabus;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface SyllabusRepository extends JpaRepository<Syllabus, Long> {

    List<Syllabus> findBySubjectId(Long subjectId);

    List<Syllabus> findBySubjectIdAndActiveTrue(Long subjectId);

    boolean existsBySubjectIdAndVersion(Long subjectId, BigDecimal version);

    @Query("SELECT s FROM Syllabus s WHERE :search IS NULL OR :search = '' OR LOWER(s.title) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Syllabus> findAllAndSearch(@Param("search") String search, Pageable pageable);
}