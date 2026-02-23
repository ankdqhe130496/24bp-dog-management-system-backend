package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.vetservice.entity.Deworming;
import vn.edu.fpt.bdbp.vetservice.repository.DewormingRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DewormingService {

    private final DewormingRepository repository;

    public Deworming create(Deworming deworming) {
        return repository.save(deworming);
    }

    public List<Deworming> getAll() {
        return repository.findAll();
    }

    public Deworming getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Deworming not found"));
    }

    public Deworming update(Integer id, Deworming updated) {
        Deworming deworming = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Deworming not found"));

        deworming.setDogCode(updated.getDogCode());
        deworming.setParasiteType(updated.getParasiteType());
        deworming.setDrugCode(updated.getDrugCode());
        deworming.setDewormingDate(updated.getDewormingDate());
        deworming.setVeterinarian(updated.getVeterinarian());
        deworming.setTrainer(updated.getTrainer());

        return repository.save(deworming);
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Deworming not found");
        }
        repository.deleteById(id);
    }
}