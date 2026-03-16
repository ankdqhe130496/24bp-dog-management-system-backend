package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.MarkType;

import java.util.List;

@Repository
public interface MarkTypeRepository extends JpaRepository<MarkType, Integer> {
    List<MarkType> findAllByIsActiveTrue();
    List<MarkType> findByNameContainingAndIsActiveTrue(String keyword);
}
