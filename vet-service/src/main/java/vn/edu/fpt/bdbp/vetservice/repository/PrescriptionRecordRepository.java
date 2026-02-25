package vn.edu.fpt.bdbp.vetservice.repository;

import vn.edu.fpt.bdbp.vetservice.entity.PrescriptionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
@Repository
public interface PrescriptionRecordRepository
        extends JpaRepository<PrescriptionRecord, Integer> {
    List<PrescriptionRecord> findByMedicalRecordId(Integer medicalRecordId);
    // Lấy danh sách thuốc theo mã bệnh án
    List<PrescriptionRecord> findByMedicalRecordCode(String medicalRecordCode);

    // Lấy danh sách bệnh án theo mã thuốc
    List<PrescriptionRecord> findByDrugCode(String drugCode);

}
