package vn.edu.fpt.bdbp.vetservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.vetservice.entity.Deworming;
import vn.edu.fpt.bdbp.vetservice.repository.DewormingRepository;
import vn.edu.fpt.bdbp.vetservice.service.DewormingService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DewormingServiceImpl implements DewormingService {

    private final DewormingRepository dewormingRepository;

    @Override
    public Deworming create(Deworming deworming) {
        return dewormingRepository.save(deworming);
    }

    @Override
    public Deworming update(Integer id, Deworming deworming) {
        Deworming existing = dewormingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Deworming not found"));

        existing.setDogCode(deworming.getDogCode());
        existing.setParasiteType(deworming.getParasiteType());
        existing.setDrugCode(deworming.getDrugCode());
        existing.setDewormingDate(deworming.getDewormingDate());
        existing.setVeterinarian(deworming.getVeterinarian());
        existing.setTrainer(deworming.getTrainer());

        return dewormingRepository.save(existing);
    }

    @Override
    public Deworming getById(Integer id) {
        return dewormingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Deworming not found"));
    }

    @Override
    public List<Deworming> getAll() {
        return dewormingRepository.findAll();
    }

    @Override
    public List<Deworming> getByDogCode(String dogCode) {
        return dewormingRepository.findByDogCode(dogCode);
    }

    @Override
    public void delete(Integer id) {
        dewormingRepository.deleteById(id);
    }
}