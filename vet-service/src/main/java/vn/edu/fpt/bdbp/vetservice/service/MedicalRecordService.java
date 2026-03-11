package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.vetservice.entity.*;
import vn.edu.fpt.bdbp.vetservice.repository.*;

import java.time.LocalDate;
import java.util.List;

/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
@Service
@RequiredArgsConstructor
public class MedicalRecordService {

    private final MedicalRecordRepository repository;
    private final PrescriptionRecordRepository prescriptionRepository;
    private final VaccinationRepository vaccinationRepository;
    private final DewormingRepository dewormingRepository;



    public MedicalRecord create(MedicalRecord medicalRecord) {

        if (repository.existsByCode(medicalRecord.getCode())) {
            throw new RuntimeException("MedicalRecord code already exists");
        }

        return repository.save(medicalRecord);
    }



    public List<MedicalRecord> getAll() {
        return repository.findAll();
    }



    public MedicalRecord getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("MedicalRecord not found"));
    }



    public MedicalRecord getByCode(String code) {
        return repository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("MedicalRecord not found"));
    }



    public MedicalRecord update(Integer id, MedicalRecord updated) {

        MedicalRecord record = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("MedicalRecord not found"));

        record.setCode(updated.getCode());
        record.setCreatedAt(updated.getCreatedAt());
        record.setDogCode(updated.getDogCode());


        return repository.save(record);
    }


    public List<MedicalRecord> search(String keyword) {

        return repository.findAll().stream()
                .filter(r ->
                        r.getCode().toLowerCase().contains(keyword.toLowerCase()) ||
                                r.getDogCode().toLowerCase().contains(keyword.toLowerCase())
                )
                .toList();
    }
    public MedicalRecord getByDogCode(String dogCode) {
        return repository.findByDogCode(dogCode)
                .orElseThrow(() -> new RuntimeException("Medical Record not found for dog: " + dogCode));
    }



//    public MedicalRecord getFullDetail(Integer id) {
//
//        MedicalRecord record = getById(id);
//
//        record.setPrescriptions(
//                prescriptionRepository.findByMedicalRecordId(id)
//        );
//
//        record.setVaccinations(
//                vaccinationRepository.findByMedicalRecordId(id)
//        );
//
//        record.setDewormings(
//                dewormingRepository.findByMedicalRecordId(id)
//        );
//
//        return record;
//    }
//
//    // =================================================
//    // 🔥 ADD PRESCRIPTION
//    // =================================================
//
//    public PrescriptionRecord addPrescription(Integer medicalRecordId,
//                                              PrescriptionRecord prescription) {
//
//        MedicalRecord record = getById(medicalRecordId);
//
//        prescription.setMedicalRecord(record);
//
//        return prescriptionRepository.save(prescription);
//    }

}