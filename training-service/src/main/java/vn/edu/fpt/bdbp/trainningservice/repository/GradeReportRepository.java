package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.GradeReport;

import java.util.Optional;

@Repository
public interface GradeReportRepository extends JpaRepository<GradeReport, Integer> {
    Optional<GradeReport> findByDogCodeAndTermSubjectId(String dogCode, Integer termSubjectId);}
