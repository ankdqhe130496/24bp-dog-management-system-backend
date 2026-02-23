package vn.edu.fpt.bdbp.vetservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.vetservice.entity.Vaccination;
import vn.edu.fpt.bdbp.vetservice.repository.VaccinationRepository;
import vn.edu.fpt.bdbp.vetservice.service.VaccinationService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VaccinationServiceImpl implements VaccinationService {

    private final VaccinationRepository vaccinationRepository;

    @Override
    public Vaccination create(Vaccination vaccination) {
        return vaccinationRepository.save(vaccination);
    }

    @Override
    public Vaccination update(Integer id, Vaccination vaccination) {
        Vaccination existing = vaccinationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vaccination not found"));

        existing.setDogCode(vaccination.getDogCode());
        existing.setVaccinationDate(vaccination.getVaccinationDate());
        existing.setVeterinarian(vaccination.getVeterinarian());
        existing.setTrainer(vaccination.getTrainer());
        existing.setDrugCode(vaccination.getDrugCode());

        return vaccinationRepository.save(existing);
    }

    @Override
    public Vaccination getById(Integer id) {
        return vaccinationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vaccination not found"));
    }

    @Override
    public List<Vaccination> getAll() {
        return vaccinationRepository.findAll();
    }

    @Override
    public List<Vaccination> getByDogCode(String dogCode) {
        return vaccinationRepository.findByDogCode(dogCode);
    }

    @Override
    public void delete(Integer id) {
        vaccinationRepository.deleteById(id);
    }
}