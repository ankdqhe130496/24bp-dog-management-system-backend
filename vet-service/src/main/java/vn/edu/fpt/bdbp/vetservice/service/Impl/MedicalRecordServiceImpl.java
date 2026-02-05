package vn.edu.fpt.bdbp.vetservice.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;
import vn.edu.fpt.bdbp.vetservice.repository.MedicalRecordRepository;
import vn.edu.fpt.bdbp.vetservice.service.MedicalRecordService;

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
public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;

    /**
     *
     * @param medicalRecord
     * @return
     */
    @Override
    @CacheEvict(value = "medical-record", allEntries = true)
    public MedicalRecord create(MedicalRecord medicalRecord) {
        return medicalRecordRepository.save(medicalRecord);
    }

    /**
     *
     * @param id
     * @param medicalRecord
     * @return
     */
    @Override
    @CacheEvict(value = "medical-record", allEntries = true)
    public MedicalRecord update(Integer id, MedicalRecord medicalRecord) {
        MedicalRecord existing = getById(id);

        existing.setCode(medicalRecord.getCode());
        existing.setDate(medicalRecord.getDate());
        existing.setDogCode(medicalRecord.getDogCode());
        existing.setVeterinarian(medicalRecord.getVeterinarian());

        return medicalRecordRepository.save(existing);
    }

    /**
     *
     * @param id
     */
    @Override
    @CacheEvict(value = "medical-record", allEntries = true)
    public void delete(Integer id) {
        medicalRecordRepository.deleteById(id);
    }

    /**
     *
     * @param id
     * @return
     */
    @Override
    @Cacheable(value = "medical-record", key = "#id")
    public MedicalRecord getById(Integer id) {
        return medicalRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "MedicalRecord not found with id: " + id));
    }

    /**
     *
     * @param medicalRecordCode
     * @return
     */
    @Override
    @Cacheable(value = "medical-record", key = "#medicalRecordCode")
    public MedicalRecord getByCode(String medicalRecordCode) {
        return medicalRecordRepository.findByCode(medicalRecordCode)
                .orElseThrow(() -> new RuntimeException(
                        "MedicalRecord not found with code: " + medicalRecordCode));
    }

    /**
     *
     * @return
     */
    @Override
    @Cacheable(value = "medical-record", key = "'all'")
    public List<MedicalRecord> getAll() {
        return medicalRecordRepository.findAll();
    }

    /**
     *
     * @param code
     * @param date
     * @param veterinarian
     * @return
     */
    @Override
    @Cacheable(
            value = "medical-record",
            key = "'search:' + #code + ':' + #date + ':' + #veterinarian"
    )
    public List<MedicalRecord> search(String code, LocalDate date, String veterinarian) {
        return medicalRecordRepository.search(code, date, veterinarian);
    }
}
