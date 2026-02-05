package vn.edu.fpt.bdbp.vetservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;

import java.util.List;
import java.util.Optional;
/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
public interface DrugRepository extends JpaRepository<Drug, Integer> {

    Optional<Drug> findByCode(String code);

    boolean existsByCode(String code);
    List<Drug> findByCodeContainingIgnoreCase(String code);

    List<Drug> findByNameContainingIgnoreCase(String name);

}
