package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.entity.Deworming;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.repository.DewormingRepository;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DewormingService {

    private final DewormingRepository repository;
    private final DrugRepository drugRepository;

    @Transactional
    public Deworming create(Deworming deworming) {
        // 1. Logic trừ tồn kho thuốc tẩy giun
        if (deworming.getDrug() != null && deworming.getDrug().getCode() != null) {
            Drug drug = drugRepository.findByCode(deworming.getDrug().getCode())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy thuốc: " + deworming.getDrug().getCode()));

            if (drug.getQuantity() < 1) {
                throw new RuntimeException("Thuốc " + drug.getName() + " trong kho đã hết!");
            }

            drug.setQuantity(drug.getQuantity() - 1);
            drugRepository.save(drug);
        }

        // Tự động gán ngày tạo nếu chưa có
        if (deworming.getCreatedAt() == null) {
            deworming.setCreatedAt(LocalDateTime.now());
        }

        return repository.save(deworming);
    }

    /**
     * Trả về trực tiếp danh sách Entity
     */
    public List<Deworming> getAll() {
        return repository.findAll();
    }

    /**
     * Trả về danh sách Entity theo mã chó
     */
    public List<Deworming> getByDogCode(String dogCode) {
        return repository.findByDogCode(dogCode);
    }

    /**
     * Trả về Entity theo ID
     */
    public Deworming getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bản ghi tẩy ký sinh trùng ID: " + id));
    }

    @Transactional
    public Deworming update(Integer id, Deworming updated) {
        Deworming deworming = getById(id);

        deworming.setDogCode(updated.getDogCode());
        deworming.setDewormingDate(updated.getDewormingDate());
        deworming.setVeterinarian(updated.getVeterinarian());
        deworming.setTrainer(updated.getTrainer());

        // --- BỔ SUNG CÁC TRƯỜNG Y KHOA MỚI ---
        deworming.setParasiteGroup(updated.getParasiteGroup()); // Nội/Ngoại ký sinh
        deworming.setParasiteType(updated.getParasiteType());   // Loại (Giun đũa, Ghẻ...)
        deworming.setNextDueDate(updated.getNextDueDate());     // Lịch nhắc lại
        deworming.setNote(updated.getNote());

        if (updated.getDrug() != null) {
            deworming.setDrug(updated.getDrug());
        }

        return repository.save(deworming);
    }

    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy bản ghi để xóa");
        }
        repository.deleteById(id);
    }
}