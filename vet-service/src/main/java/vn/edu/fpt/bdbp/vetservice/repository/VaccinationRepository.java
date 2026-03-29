package vn.edu.fpt.bdbp.vetservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.vetservice.entity.Vaccination;

import java.util.List;
import java.util.Optional;

@Repository
public interface VaccinationRepository extends JpaRepository<Vaccination, Integer> {

    // Xem lịch sử tiêm của một con chó (Sắp xếp theo ngày mới nhất)
    List<Vaccination> findByDogCodeOrderByVaccinationDateDesc(String dogCode);

    // Tìm tất cả các ca tiêm chủng sử dụng một loại vaccine cụ thể
    List<Vaccination> findByDrugCode(String drugCode);

    // Tìm kiếm vaccine theo bác sĩ thực hiện (phục vụ báo cáo)
    List<Vaccination> findByVeterinarian(String veterinarian);
}