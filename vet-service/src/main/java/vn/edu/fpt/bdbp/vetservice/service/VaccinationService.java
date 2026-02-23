package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.vetservice.entity.Vaccination;
import vn.edu.fpt.bdbp.vetservice.repository.VaccinationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VaccinationService {

    private final VaccinationRepository repository;

    public Vaccination create(Vaccination vaccination) {
        return repository.save(vaccination);
    }

    public List<Vaccination> getAll() {
        return repository.findAll();
    }

    public Vaccination getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vaccination not found"));
    }

    public Vaccination update(Integer id, Vaccination updated) {
        Vaccination vaccination = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vaccination not found"));

        vaccination.setDogCode(updated.getDogCode());
        vaccination.setVaccinationDate(updated.getVaccinationDate());
        vaccination.setVeterinarian(updated.getVeterinarian());
        vaccination.setTrainer(updated.getTrainer());
        vaccination.setDrugCode(updated.getDrugCode());

        return repository.save(vaccination);
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Vaccination not found");
        }
        repository.deleteById(id);
    }
}