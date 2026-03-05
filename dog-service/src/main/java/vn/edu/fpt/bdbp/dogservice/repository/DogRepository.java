package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;

import java.util.List;

/**
 * Repository chó: JPA + tìm theo dogCode, tìm theo coupleId.
 */
@Repository
public interface DogRepository extends JpaRepository<Dog, Long> {

    /** Tìm chó theo mã chó (dog_code). */
    Dog findByDogCode(String dogCode);

    /** Danh sách chó con thuộc một cặp đôi (theo couple_id). */
    List<Dog> findByCouple_Id(Long coupleId);
}
