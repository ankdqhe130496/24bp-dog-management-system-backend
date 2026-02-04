package vn.edu.fpt.bdbp.vetservice.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;
import vn.edu.fpt.bdbp.vetservice.repository.MedicalRecordRepository;
import vn.edu.fpt.bdbp.vetservice.service.MedicalRecordService;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;

    @Override
    public MedicalRecord create(MedicalRecord medicalRecord) {
        return medicalRecordRepository.save(medicalRecord);
    }


    @Override
    public MedicalRecord update(Integer id, MedicalRecord medicalRecord) {
        MedicalRecord existing = getById(id);

        existing.setMedicalRecordCode(medicalRecord.getMedicalRecordCode());
        existing.setDate(medicalRecord.getDate());
        existing.setDogCode(medicalRecord.getDogCode());
        existing.setVeterinarian(medicalRecord.getVeterinarian());

        return medicalRecordRepository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        medicalRecordRepository.deleteById(id);
    }

    @Override
    public MedicalRecord getById(Integer id) {
        return medicalRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MedicalRecord not found with id: " + id));
    }

    @Override
    public MedicalRecord getByCode(String medicalRecordCode) {
        return medicalRecordRepository.findByMedicalRecordCode(medicalRecordCode)
                .orElseThrow(() -> new RuntimeException(
                        "MedicalRecord not found with code: " + medicalRecordCode));
    }

    @Override
    public List<MedicalRecord> getAll() {
        return medicalRecordRepository.findAll();
    }
    @Override
    public List<MedicalRecord> search(String code, LocalDate date, String veterinarian) {
        return medicalRecordRepository.search(code, date, veterinarian);
    }
}
