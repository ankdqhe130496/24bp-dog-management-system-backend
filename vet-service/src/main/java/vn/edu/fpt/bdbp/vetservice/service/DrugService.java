package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service quản lý danh mục Thuốc, Vaccine và Thuốc tẩy ký sinh trùng.
 * Hỗ trợ 3 loại chính: TREATMENT, VACCINE, DEWORMING.
 */
@Service
@RequiredArgsConstructor
public class DrugService {

    private final DrugRepository repository;

    @Transactional
    public Drug create(Drug drug) {
        if (repository.existsByCode(drug.getCode())) {
            throw new RuntimeException("Mã thuốc/vaccine đã tồn tại: " + drug.getCode());
        }

        // Tự động gán ngày tạo nếu chưa có
        if (drug.getCreatedAt() == null) {
            drug.setCreatedAt(LocalDateTime.now());
        }

        return repository.save(drug);
    }

    @Transactional(readOnly = true)
    public List<Drug> getAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Drug getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thông tin với ID: " + id));
    }

    @Transactional(readOnly = true)
    public Drug getByCode(String code) {
        return repository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy mã: " + code));
    }

    @Transactional
    public Drug update(Integer id, Drug updated) {
        Drug drug = getById(id);

        drug.setName(updated.getName());
        drug.setQuantity(updated.getQuantity());
        drug.setType(updated.getType()); // Cập nhật loại: TREATMENT, VACCINE, DEWORMING
        drug.setUnit(updated.getUnit()); // Cập nhật đơn vị: Viên, Liều, Chai, Lọ...

        // Cập nhật ngày sửa đổi cuối cùng nếu Entity của bạn có trường updatedAt
        // drug.setUpdatedAt(LocalDateTime.now());

        return repository.save(drug);
    }

    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy dữ liệu để xóa");
        }
        repository.deleteById(id);
    }

    /**
     * Tìm kiếm thuốc theo tên hoặc mã code phục vụ kê đơn nhanh
     */
    @Transactional(readOnly = true)
    public List<Drug> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return repository.findAll();
        }
        // Tìm kiếm linh hoạt theo cả tên và mã thuốc
        return repository.findByNameContainingIgnoreCaseOrCodeContainingIgnoreCase(keyword, keyword);
    }

    /**
     * Lọc danh sách theo loại (Dùng cho các màn hình riêng biệt: Tiêm phòng, Tẩy giun)
     */
    @Transactional(readOnly = true)
    public List<Drug> getByType(String type) {
        // Giả sử repository có hàm findByType
        // return repository.findByType(type);
        return repository.findAll().stream()
                .filter(d -> d.getType().name().equalsIgnoreCase(type))
                .toList();
    }
}