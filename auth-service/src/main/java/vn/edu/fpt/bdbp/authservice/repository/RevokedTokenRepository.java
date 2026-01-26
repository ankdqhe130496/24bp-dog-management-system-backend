package vn.edu.fpt.bdbp.authservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.authservice.entity.RevokedToken;

public interface RevokedTokenRepository extends JpaRepository<RevokedToken, Long> {
    boolean existsByToken(String token);
}