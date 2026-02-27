package vn.edu.fpt.bdbp.vetservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.vetservice.entity.Visit;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface VisitRepository extends JpaRepository<Visit, Integer> {

    // Lấy tất cả visit theo medicalRecordId
    List<Visit> findByMedicalRecord_Id(Integer medicalRecordId);

    List<Visit> findByVisitDate(LocalDate visitDate);

    List<Visit> findByVeterinarianContainingIgnoreCase(String veterinarian);

    List<Visit> findByMedicalRecord_IdOrderByVisitDateDesc(Integer medicalRecordId);

}