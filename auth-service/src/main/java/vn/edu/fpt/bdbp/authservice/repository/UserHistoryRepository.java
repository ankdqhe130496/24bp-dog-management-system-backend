package vn.edu.fpt.bdbp.authservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.authservice.entity.UserHistoryEntity;

@Repository
public interface UserHistoryRepository extends JpaRepository<UserHistoryEntity, Long> {
}