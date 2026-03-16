package vn.edu.fpt.bdbp.trainningservice.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;

import java.util.List;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Integer> {
    List<Subject> findAllByIsActiveTrue();
    List<Subject> findBySubjectNameContainingAndIsActiveTrue(String keyword);
}
