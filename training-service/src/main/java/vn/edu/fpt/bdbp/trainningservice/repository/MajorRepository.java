package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.Grade;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;

import java.util.Optional;

@Repository
public interface MajorRepository extends JpaRepository<Major, Long> {

}