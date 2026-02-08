package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;

@Repository
public interface DogRepository extends JpaRepository<Dog, Long> {
    Dog findByDogCode(String dogCode);
}
