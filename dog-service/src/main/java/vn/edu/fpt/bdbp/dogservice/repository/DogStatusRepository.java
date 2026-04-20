package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;

import java.util.Optional;

@Repository
public interface DogStatusRepository extends JpaRepository<DogStatus, Long> {

    Optional<DogStatus> findByStatusName(String statusName);
}
