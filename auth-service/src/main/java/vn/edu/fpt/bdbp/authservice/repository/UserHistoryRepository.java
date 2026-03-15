package vn.edu.fpt.bdbp.authservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.authservice.entity.UserHistoryEntity;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 15/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 15/03/2026
 *
 *
 */
@Repository
public interface UserHistoryRepository extends JpaRepository<UserHistoryEntity, Long> {
}