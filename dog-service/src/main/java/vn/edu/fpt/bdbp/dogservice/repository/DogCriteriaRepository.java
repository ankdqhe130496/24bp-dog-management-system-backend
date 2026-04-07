package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.dogservice.entity.DogCriteria;

import java.util.List;
import java.util.Optional;

@Repository
public interface DogCriteriaRepository extends JpaRepository<DogCriteria, Long> {

    /** Danh sách tiêu chí đã gán cho chó theo dogCode. */
    List<DogCriteria> findByDog_DogCodeOrderByIdAsc(String dogCode);

    /** Kiểm tra đã gán tiêu chí cho chó chưa (tránh trùng). */
    Optional<DogCriteria> findByDog_DogCodeAndCriteria_Id(String dogCode, Long criteriaId);

    List<DogCriteria> findByCriteria_Id(Long criteriaId);
}
