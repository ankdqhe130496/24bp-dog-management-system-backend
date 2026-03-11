package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.dogservice.entity.DogWeight;

import java.util.List;

@Repository
public interface DogWeightRepository extends JpaRepository<DogWeight, Long> {
    /** Cân nặng của một chó theo dog_code, sắp xếp ngày mới nhất trước. */
    List<DogWeight> findByDog_DogCodeOrderByWeightDateDesc(String dogCode);
}
