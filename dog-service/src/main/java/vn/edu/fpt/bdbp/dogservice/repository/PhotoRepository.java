package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.dogservice.entity.Photo;

import java.util.List;

/**
 * Repository ảnh chó: JPA + tìm danh sách ảnh theo dogCode.
 */
@Repository
public interface PhotoRepository extends JpaRepository<Photo, Long> {

    /** Danh sách ảnh của chó theo dog_code. */
    List<Photo> findByDogCode(String dogCode);
}
