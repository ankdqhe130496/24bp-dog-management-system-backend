package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.TermSubject;

import java.util.List;

@Repository
public interface TermSubjectRepository extends JpaRepository<TermSubject, Integer> {
    List<TermSubject> findAllByIsActiveTrue();
    List<TermSubject> findByTermCodeAndIsActiveTrue(Integer termCode);

    List<TermSubject> findBySubjectIdAndIsActiveTrue(Integer subjectId);
}
