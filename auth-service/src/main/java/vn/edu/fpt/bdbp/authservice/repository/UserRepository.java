package vn.edu.fpt.bdbp.authservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;

import java.util.Optional;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByUsername(String username);

    boolean existsByUsername(String username);

    @Query("""
        SELECT COUNT(u)
        FROM UserEntity u
        WHERE (:enabled IS NULL OR u.enabled = :enabled)
        AND (:roleName IS NULL OR u.role.name = :roleName)
    """)
    long countUsers(Boolean enabled, String roleName);
}