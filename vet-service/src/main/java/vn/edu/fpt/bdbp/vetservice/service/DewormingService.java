package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.entity.Deworming;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.repository.DewormingRepository;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DewormingService {

    private final DewormingRepository repository;
    private final DrugRepository drugRepository; // Thêm để trừ kho

    @Transactional
    public Deworming create(Deworming deworming) {
        // 1. Logic trừ tồn kho thuốc tẩy giun
        if (deworming.getDrug() != null) {
            Drug drug = drugRepository.findByCode(deworming.getDrug().getCode())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy thuốc tẩy giun: " + deworming.getDrug().getCode()));

            if (drug.getQuantity() < 1) { // Giả sử mỗi lần tẩy giun dùng 1 đơn vị
                throw new RuntimeException("Thuốc tẩy giun trong kho đã hết!");
            }

            drug.setQuantity(drug.getQuantity() - 1);
            drugRepository.save(drug);
        }

        return repository.save(deworming);
    }

    public List<Deworming> getAll() {
        return repository.findAll();
    }

    // Thêm hàm này để FE gọi theo mã chó
    public List<Deworming> getByDogCode(String dogCode) {
        return repository.findByDogCode(dogCode);
    }

    public Deworming getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Deworming record not found"));
    }

    @Transactional
    public Deworming update(Integer id, Deworming updated) {
        Deworming deworming = getById(id);

        deworming.setDogCode(updated.getDogCode());
        deworming.setParasiteType(updated.getParasiteType());
        deworming.setDrug(updated.getDrug());
        deworming.setDewormingDate(updated.getDewormingDate());
        deworming.setVeterinarian(updated.getVeterinarian());
        deworming.setTrainer(updated.getTrainer());

        return repository.save(deworming);
    }

    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Deworming record not found");
        }
        repository.deleteById(id);
    }
}