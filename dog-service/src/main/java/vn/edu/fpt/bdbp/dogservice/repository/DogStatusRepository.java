package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;

public interface DogStatusRepository extends JpaRepository<DogStatus, Long> {
}
