package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.entity.*;
import vn.edu.fpt.bdbp.vetservice.repository.*;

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
public class MedicalRecordService {

    private final MedicalRecordRepository repository;

    @Transactional
    public MedicalRecord create(MedicalRecord medicalRecord) {
        if (repository.existsByCode(medicalRecord.getCode())) {
            throw new RuntimeException("Mã bệnh án đã tồn tại: " + medicalRecord.getCode());
        }
        // Thiết lập ngày tạo nếu FE không gửi lên
        if (medicalRecord.getCreatedAt() == null) {
            medicalRecord.setCreatedAt(java.time.LocalDateTime.now());
        }
        return repository.save(medicalRecord);
    }

    public List<MedicalRecord> getAll() {
        return repository.findAll();
    }

    public MedicalRecord getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh án ID: " + id));
    }

    public MedicalRecord getByCode(String code) {
        return repository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh án mã: " + code));
    }

    // 🔥 HÀM QUAN TRỌNG: Giải quyết lỗi đỏ ở Controller
    public MedicalRecord getByDogCode(String dogCode) {
        return repository.findByDogCode(dogCode)
                .orElseThrow(() -> new RuntimeException("Chó có mã " + dogCode + " chưa có hồ sơ bệnh án."));
    }

    @Transactional
    public MedicalRecord update(Integer id, MedicalRecord updated) {
        MedicalRecord record = getById(id);

        // Chỉ cập nhật các thông tin được phép thay đổi
        record.setCode(updated.getCode());
        record.setDogCode(updated.getDogCode());

        // Cập nhật trạng thái sức khỏe (Để hiện Badge Xanh/Đỏ ở FE)
        if (updated.getCurrentHealthStatus() != null) {
            record.setCurrentHealthStatus(updated.getCurrentHealthStatus());
        }

        if (updated.getLastVisitDate() != null) {
            record.setLastVisitDate(updated.getLastVisitDate());
        }

        return repository.save(record);
    }

    /**
     * Tối ưu Search: Lọc trực tiếp dưới DB thay vì dùng Stream
     */
    public List<MedicalRecord> search(String keyword) {
        if (keyword == null || keyword.isBlank()) return getAll();
        // Giả sử bạn dùng Repository để tìm kiếm (Tốt hơn Stream)
        // return repository.findByCodeContainingIgnoreCaseOrDogCodeContainingIgnoreCase(keyword, keyword);

        // Hoặc giữ nguyên stream nếu bảng dữ liệu nhỏ (< 1000 dòng)
        return repository.findAll().stream()
                .filter(r -> r.getCode().toLowerCase().contains(keyword.toLowerCase()) ||
                        r.getDogCode().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
}