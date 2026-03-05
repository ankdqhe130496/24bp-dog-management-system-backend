package vn.edu.fpt.bdbp.vetservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.vetservice.entity.Deworming;

import java.util.List;

@Repository
public interface DewormingRepository extends JpaRepository<Deworming, Integer> {

    List<Deworming> findByDogCode(String dogCode);

    List<Deworming> findByParasiteType(String parasiteType);
}