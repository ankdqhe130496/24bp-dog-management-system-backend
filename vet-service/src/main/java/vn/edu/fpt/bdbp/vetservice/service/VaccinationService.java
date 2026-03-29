package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.entity.Vaccination;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;
import vn.edu.fpt.bdbp.vetservice.repository.VaccinationRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VaccinationService {

    private final VaccinationRepository repository;
    private final DrugRepository drugRepository;

    @Transactional
    public Vaccination create(Vaccination vaccination) {
        if (vaccination.getDrugCodeStr() != null) {
            Drug vaccine = drugRepository.findByCode(vaccination.getDrugCodeStr())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy Vaccine mã: " + vaccination.getDrugCodeStr()));

            if (vaccine.getQuantity() < 1) {
                throw new RuntimeException("Vaccine đã hết kho!");
            }
            vaccine.setQuantity(vaccine.getQuantity() - 1);
            drugRepository.save(vaccine);
        }

        if (vaccination.getCreatedAt() == null) {
            vaccination.setCreatedAt(LocalDateTime.now());
        }
        return repository.save(vaccination);
    }

    public List<Vaccination> getAll() {
        return repository.findAll();
    }

    public List<Vaccination> getByDogCode(String dogCode) {
        return repository.findByDogCodeOrderByVaccinationDateDesc(dogCode);
    }

    public Vaccination getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lịch sử tiêm ID: " + id));
    }

    @Transactional
    public Vaccination update(Integer id, Vaccination updated) {
        Vaccination vaccination = getById(id);
        vaccination.setDogCode(updated.getDogCode());
        vaccination.setVaccinationDate(updated.getVaccinationDate());
        vaccination.setVeterinarian(updated.getVeterinarian());
        vaccination.setTrainer(updated.getTrainer());
        vaccination.setDrugCodeStr(updated.getDrugCodeStr());
        vaccination.setTargetDisease(updated.getTargetDisease());
        vaccination.setNextDueDate(updated.getNextDueDate());
        vaccination.setNote(updated.getNote());
        return repository.save(vaccination);
    }
}