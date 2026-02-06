package vn.edu.fpt.bdbp.vetservice.service;

import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;

import java.time.LocalDate;
import java.util.List;
/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
public interface MedicalRecordService {

    MedicalRecord create(MedicalRecord medicalRecord);

    MedicalRecord update(Integer id, MedicalRecord medicalRecord);

    void delete(Integer id);

    MedicalRecord getById(Integer id);

    MedicalRecord getByCode(String medicalRecordCode);

    List<MedicalRecord> getAll();

    List<MedicalRecord> search(String code, LocalDate date, String veterinarian);
}
