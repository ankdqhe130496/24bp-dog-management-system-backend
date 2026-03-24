package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;

import java.util.List;
/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
@Service
@RequiredArgsConstructor
public class DrugService {

    private final DrugRepository repository;

    @Transactional
    public Drug create(Drug drug) {
        if (repository.existsByCode(drug.getCode())) {
            throw new RuntimeException("Drug code already exists: " + drug.getCode());
        }
        return repository.save(drug);
    }

    public List<Drug> getAll() {
        return repository.findAll();
    }

    public Drug getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Drug not found with id: " + id));
    }

    public Drug getByCode(String code) {
        return repository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Drug not found with code: " + code));
    }

    @Transactional
    public Drug update(Integer id, Drug updated) {
        Drug drug = getById(id);

        drug.setName(updated.getName());
        drug.setQuantity(updated.getQuantity());
        drug.setType(updated.getType()); // Cập nhật thêm loại thuốc
        drug.setUnit(updated.getUnit()); // Cập nhật đơn vị tính
        // drug.setExpiryDate(updated.getExpiryDate()); // Nếu có ngày hết hạn

        return repository.save(drug);
    }

    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Drug not found");
        }
        repository.deleteById(id);
    }

    /**
     * Tối ưu Search: Gọi xuống Database thay vì filter bằng Stream
     */
    public List<Drug> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return repository.findAll();
        }
        // Giả sử bạn muốn ưu tiên tìm theo tên trước, nếu không có thì tìm theo code
        return repository.findByNameContainingIgnoreCase(keyword);
    }
}