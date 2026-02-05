package vn.edu.fpt.bdbp.vetservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Integer> {

    Optional<MedicalRecord> findByCode(String code);

    @Query("""
        SELECT m FROM MedicalRecord m
        WHERE (:code IS NULL OR m.code LIKE %:code%)
          AND (:date IS NULL OR m.date = :date)
          AND (:vet IS NULL OR m.veterinarian LIKE %:vet%)
    """)
    List<MedicalRecord> search(
            @Param("code") String code,
            @Param("date") LocalDate date,
            @Param("vet") String vet
    );
}
