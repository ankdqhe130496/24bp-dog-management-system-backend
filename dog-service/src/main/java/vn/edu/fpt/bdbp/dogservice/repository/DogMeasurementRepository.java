package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.dogservice.entity.DogMeasurement;

import java.util.List;

@Repository
public interface DogMeasurementRepository extends JpaRepository<DogMeasurement, Long> {

    List<DogMeasurement> findByDog_DogCodeOrderByMeasuredAtDesc(String dogCode);
}
