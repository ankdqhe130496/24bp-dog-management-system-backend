package vn.edu.fpt.bdbp.authservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;

import java.util.Optional;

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