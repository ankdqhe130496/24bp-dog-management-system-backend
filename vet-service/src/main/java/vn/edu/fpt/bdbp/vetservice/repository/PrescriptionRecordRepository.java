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

    // Lấy theo Visit
    List<PrescriptionRecord> findByVisit_Id(Integer visitId);

    // Lấy theo MedicalRecord thông qua Visit
    List<PrescriptionRecord> findByVisit_MedicalRecord_Id(Integer medicalRecordId);

    // Lấy theo Drug code
    List<PrescriptionRecord> findByDrug_Code(String code);
}
