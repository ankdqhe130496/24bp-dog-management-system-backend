package vn.edu.fpt.bdbp.vetservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.vetservice.entity.DiseaseDictionary;
import java.util.List;

public interface DiseaseDictionaryRepository extends JpaRepository<DiseaseDictionary, Integer> {
    // Tìm kiếm bệnh theo tên hoặc mã để bác sĩ tra cứu nhanh
    List<DiseaseDictionary> findByDiseaseNameContainingIgnoreCaseOrDiseaseCodeContainingIgnoreCase(String name, String code);

    // Lọc bệnh theo nhóm (Tiêu hóa, Hô hấp...)
    List<DiseaseDictionary> findByCategory(String category);
}