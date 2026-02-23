package vn.edu.fpt.bdbp.vetservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.vetservice.entity.Vaccination;

import java.util.List;
import java.util.Optional;

@Repository
public interface VaccinationRepository extends JpaRepository<Vaccination, Integer> {

    List<Vaccination> findByDogCode(String dogCode);

    Optional<Vaccination> findByDrugCode(String drugCode);
}