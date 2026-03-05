package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.MarkType;

@Repository
public interface MarkTypeRepository extends JpaRepository<MarkType, Integer> {
    Page<MarkType> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
