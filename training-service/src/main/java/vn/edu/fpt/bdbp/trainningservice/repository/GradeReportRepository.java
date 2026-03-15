package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.GradeReport;

import java.util.List;
import java.util.Optional;

@Repository
public interface GradeReportRepository extends JpaRepository<GradeReport, Integer> {
    List<GradeReport> findAllByIsActiveTrue();
    List<GradeReport> findByDogCodeContainingAndIsActiveTrue(String dogCode);
    Optional<GradeReport> findByDogCodeAndTermSubjectId(String dogCode, Integer termSubjectId);
}
