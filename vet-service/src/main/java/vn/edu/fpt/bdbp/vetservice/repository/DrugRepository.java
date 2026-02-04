package vn.edu.fpt.bdbp.vetservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;

import java.util.List;
import java.util.Optional;

public interface DrugRepository extends JpaRepository<Drug, Integer> {

    Optional<Drug> findByDrugCode(String drugCode);

    boolean existsByDrugCode(String drugCode);
    List<Drug> findByDrugCodeContainingIgnoreCase(String code);

    List<Drug> findByDrugNameContainingIgnoreCase(String name);

}
