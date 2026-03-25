package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.dogservice.entity.BreedingStatus;

@Repository
public interface BreedingStatusRepository extends JpaRepository<BreedingStatus, Long> {
}

