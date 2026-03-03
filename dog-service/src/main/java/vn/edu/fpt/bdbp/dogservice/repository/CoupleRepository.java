package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;

/**
 * Repository cặp đôi: JPA chuẩn (findById, findAll, save, ...).
 */
@Repository
public interface CoupleRepository extends JpaRepository<Couple, Long> {
}
