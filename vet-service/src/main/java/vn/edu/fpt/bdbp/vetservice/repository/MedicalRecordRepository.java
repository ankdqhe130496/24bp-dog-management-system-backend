package vn.edu.fpt.bdbp.vetservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;

import java.util.Optional;

/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Integer> {

    Optional<MedicalRecord> findByCode(String code);

    boolean existsByCode(String code);
    Optional<MedicalRecord> findByDogCode(String dogCode);

}