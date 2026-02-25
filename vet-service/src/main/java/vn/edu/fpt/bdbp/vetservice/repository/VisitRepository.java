package vn.edu.fpt.bdbp.vetservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.vetservice.entity.Visit;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface VisitRepository extends JpaRepository<Visit, Integer> {

    // Lấy tất cả visit theo medicalRecordId
    List<Visit> findByMedicalRecordId(Integer medicalRecordId);

    // Lấy visit theo ngày khám
    List<Visit> findByVisitDate(LocalDate visitDate);

    // Lấy visit theo tên bác sĩ
    List<Visit> findByVeterinarianNameContainingIgnoreCase(String veterinarianName);

    // Lấy visit theo medicalRecordId và sắp xếp ngày giảm dần
    List<Visit> findByMedicalRecordIdOrderByVisitDateDesc(Integer medicalRecordId);

}