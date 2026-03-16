package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;

import java.util.List;

@Repository
public interface SemesterRepository extends JpaRepository <Semester, Integer> {
    List<Semester> findAllByIsActiveTrue();
    List<Semester> findByTermCodeAndIsActiveTrue(Integer termCode);
}
