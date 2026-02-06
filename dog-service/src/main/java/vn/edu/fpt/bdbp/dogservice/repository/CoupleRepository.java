package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;

public interface CoupleRepository extends JpaRepository<Couple, Long> {
}
