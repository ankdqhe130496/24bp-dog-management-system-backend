package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;

public interface DogRepository extends JpaRepository<Dog, Long> {
    Dog findByDogCode(String dogCode);
}
