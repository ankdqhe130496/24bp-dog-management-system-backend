package vn.edu.fpt.bdbp.authservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByUsername(String username);

    boolean existsByUsername(String username);


}