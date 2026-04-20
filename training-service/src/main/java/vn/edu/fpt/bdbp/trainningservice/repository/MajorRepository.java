package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.Grade;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;

import java.util.Optional;

@Repository
public interface MajorRepository extends JpaRepository<Major, Long> {
    @Query("SELECT m FROM Major m WHERE :search IS NULL OR :search = '' OR LOWER(m.name) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Major> findAllAndSearch(@Param("search") String search, Pageable pageable);
}